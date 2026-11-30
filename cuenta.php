<?php
declare(strict_types=1);

ini_set('session.use_strict_mode', '1');
ini_set('session.use_only_cookies', '1');
session_name('tiempo_cuenta');
session_set_cookie_params([
    'path' => rtrim(dirname($_SERVER['SCRIPT_NAME']), '/') . '/',
    'httponly' => true, 'samesite' => 'Lax',
    'secure' => !empty($_SERVER['HTTPS']) && $_SERVER['HTTPS'] !== 'off',
]);
session_start();
header('Cache-Control: no-store');
header('Referrer-Policy: no-referrer');

function conexion(): PDO {
    static $db;
    return $db ??= new PDO(
        getenv('TIEMPO_DSN') ?: 'mysql:host=localhost;dbname=planificador_estudio;charset=utf8mb4',
        getenv('TIEMPO_DB_USUARIO') ?: 'root', getenv('TIEMPO_DB_CLAVE') ?: '',
        [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION, PDO::ATTR_EMULATE_PREPARES => false]
    );
}

function consulta(string $sql, array $valores): PDOStatement {
    $stmt = conexion()->prepare($sql);
    $stmt->execute($valores);
    return $stmt;
}

function campo(string $nombre): string {
    return is_string($_POST[$nombre] ?? null) ? $_POST[$nombre] : '';
}

function escapar(string $texto): string {
    return htmlspecialchars($texto, ENT_QUOTES | ENT_SUBSTITUTE, 'UTF-8');
}

function ir(string $vista): never {
    header('Location: cuenta.php?vista=' . $vista, true, 303);
    exit;
}

function renovarSesion(): void {
    $_SESSION = [];
    session_regenerate_id(true);
}

$titulos = ['ingreso' => 'Iniciar sesión', 'registro' => 'Crear cuenta',
    'recuperar' => 'Recuperar contraseña', 'panel' => 'Mi panel'];
$vista = $_GET['vista'] ?? 'ingreso';
if (!is_string($vista) || !isset($titulos[$vista])) {
    http_response_code(404);
    exit('Página desconocida.');
}
$_SESSION['csrf'] ??= bin2hex(random_bytes(32));
$error = '';
$panel = null;
try {
    if ($_SERVER['REQUEST_METHOD'] === 'POST') {
        if (!hash_equals($_SESSION['csrf'], campo('csrf'))) {
            http_response_code(403);
            throw new DomainException('El formulario caducó. Vuelve a intentarlo.');
        }
        if ($vista === 'panel') {
            renovarSesion();
            ir('ingreso');
        }
        $correo = strtolower(trim(campo('correo')));
        $clave = campo('clave');
        if (strlen($correo) > 254 || !filter_var($correo, FILTER_VALIDATE_EMAIL)) {
            throw new DomainException('Escribe un correo válido.');
        }
        if ($vista === 'ingreso') {
            $stmt = consulta('CALL PreTiempo_acceso_por_correo(?)', [$correo]);
            $cuenta = $stmt->fetch(PDO::FETCH_ASSOC);
            $stmt->closeCursor();
            $hash = $cuenta['us_clave_hash'] ?? null;
            $hashDePrueba = '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.';
            $valida = strlen($clave) <= 72 && !str_contains($clave, "\0")
                && password_verify($clave, $hash ?? $hashDePrueba);
            if (!$valida || $hash === null) {
                throw new DomainException('Revisa tu correo y contraseña.');
            }
            renovarSesion();
            $_SESSION['usuario'] = $cuenta['us_id'];
            $_SESSION['version'] = $cuenta['us_version_sesion'];
            ir('panel');
        }
        if (mb_strlen($clave) < 10 || strlen($clave) > 72 || str_contains($clave, "\0")) {
            throw new DomainException('Elige una contraseña de al menos 10 caracteres y hasta 72 bytes.');
        }
        if ($clave !== campo('confirmacion')) {
            throw new DomainException('Las contraseñas deben coincidir.');
        }
        $codigoNuevo = strtoupper(bin2hex(random_bytes(16)));
        $hashCodigo = hash('sha256', $codigoNuevo);
        $hashClave = password_hash($clave, PASSWORD_DEFAULT);
        if ($vista === 'registro') {
            $nombre = trim(campo('nombre'));
            $apellido = trim(campo('apellido'));
            if ($nombre === '' || $apellido === '' || max(mb_strlen($nombre), mb_strlen($apellido)) > 100) {
                throw new DomainException('Escribe tu nombre y apellido, de hasta 100 caracteres cada uno.');
            }
            consulta('CALL PreTiempo_registrar_cuenta(?,?,?,?,?)',
                [$nombre, $apellido, $correo, $hashClave, $hashCodigo])->closeCursor();
        } else {
            $codigo = strtoupper(str_replace([' ', '-'], '', trim(campo('codigo'))));
            $stmt = consulta('CALL PreTiempo_restablecer_clave(?,?,?,?)',
                [$correo, hash('sha256', $codigo), $hashClave, $hashCodigo]);
            $cambios = $stmt->rowCount();
            $stmt->closeCursor();
            if ($cambios !== 1) {
                throw new DomainException('Revisa el correo y el código de recuperación.');
            }
        }
        renovarSesion();
        $_SESSION['codigo_nuevo'] = implode('-', str_split($codigoNuevo, 4));
        ir('ingreso');
    }
    if ($vista === 'panel') {
        if (!isset($_SESSION['usuario'], $_SESSION['version'])) {
            ir('ingreso');
        }
        $stmt = consulta('CALL PreTiempo_panel_usuario(?,?)', [$_SESSION['usuario'], $_SESSION['version']]);
        $panel = $stmt->fetch(PDO::FETCH_ASSOC);
        $stmt->closeCursor();
        if (!$panel) {
            renovarSesion();
            ir('ingreso');
        }
    } elseif ($vista === 'ingreso' && isset($_SESSION['usuario'])) {
        ir('panel');
    }
} catch (DomainException $e) {
    $error = $e->getMessage();
} catch (PDOException $e) {
    if (($e->errorInfo[1] ?? 0) === 1062 && $vista === 'registro') {
        $error = 'Ese correo ya tiene cuenta. Puedes iniciar sesión o recuperar tu contraseña.';
    } else {
        http_response_code(503);
        $error = 'No se pudo acceder a la base de datos. Comprueba MySQL e importa el SQL actualizado.';
    }
}
$codigoNuevo = $_SESSION['codigo_nuevo'] ?? '';
unset($_SESSION['codigo_nuevo']);
?>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
    <title><?= $titulos[$vista] ?> · Tiempo con Propósito</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header>
    <div class="headnav">
        <a href="index.html"><img class="icono" src="img/icono reloj.png" alt="Inicio"></a>
        <div><p class="titulo">Tiempo con Propósito</p><p class="subtitulo">Tus 1.440 minutos, con intención</p></div>
    </div>
    <nav>
        <?php if ($vista === 'panel' && $panel): ?>
            <form class="salida" method="post"><input type="hidden" name="csrf" value="<?= escapar($_SESSION['csrf']) ?>">
                <button class="item inicio" type="submit">Cerrar sesión</button></form>
        <?php elseif ($vista === 'ingreso'): ?>
            <a class="item inicio" href="cuenta.php?vista=registro">Crear cuenta</a>
        <?php else: ?>
            <a class="item inicio" href="cuenta.php?vista=ingreso">Iniciar sesión</a>
        <?php endif; ?>
    </nav>
</header>
<main class="cuenta">
<?php if ($error !== ''): ?><p class="aviso" role="alert"><?= escapar($error) ?></p><?php endif; ?>
<?php if ($vista === 'panel' && $panel): ?>
    <section class="resumen">
        <h1>Mi panel</h1><p><?= escapar($panel['us_nombre'] . ' ' . $panel['us_apellido']) ?></p>
        <dl class="metricas">
        <?php foreach (['materias'=>'Materias', 'planes'=>'Planes de estudio', 'eventos_pendientes'=>'Eventos pendientes', 'minutos_estudiados'=>'Minutos estudiados'] as $llave => $etiqueta): ?>
            <div><dt><?= $etiqueta ?></dt><dd><?= (int)$panel[$llave] ?></dd></div>
        <?php endforeach; ?>
        </dl>
    </section>
<?php elseif ($vista !== 'panel'): ?>
    <?php if ($codigoNuevo !== ''): ?>
        <section class="aviso"><h2>Guarda tu código de recuperación</h2>
        <p>Lo necesitarás si olvidas la contraseña. Cópialo antes de continuar.</p>
        <code><?= escapar($codigoNuevo) ?></code></section>
    <?php endif; ?>
    <form method="post">
        <h1><?= $titulos[$vista] ?></h1>
        <input type="hidden" name="csrf" value="<?= escapar($_SESSION['csrf']) ?>">
        <?php if ($vista === 'registro'): ?>
            <label>Nombre<input name="nombre" type="text" maxlength="100" autocomplete="given-name" required value="<?= escapar(campo('nombre')) ?>"></label>
            <label>Apellido<input name="apellido" type="text" maxlength="100" autocomplete="family-name" required value="<?= escapar(campo('apellido')) ?>"></label>
        <?php endif; ?>
        <label>Correo electrónico<input name="correo" type="email" maxlength="254" autocomplete="username" required value="<?= escapar(campo('correo')) ?>"></label>
        <?php if ($vista === 'recuperar'): ?>
            <label>Código de recuperación<input name="codigo" type="text" autocomplete="off" required></label>
        <?php endif; ?>
        <label><?= $vista === 'recuperar' ? 'Nueva contraseña' : 'Contraseña' ?>
            <input name="clave" type="password" autocomplete="<?= $vista === 'ingreso' ? 'current-password' : 'new-password' ?>" required></label>
        <?php if ($vista !== 'ingreso'): ?>
            <p>Usa al menos 10 caracteres.</p>
            <label>Confirmar contraseña<input name="confirmacion" type="password" autocomplete="new-password" required></label>
        <?php endif; ?>
        <button type="submit"><?= $vista === 'recuperar' ? 'Guardar nueva contraseña' : $titulos[$vista] ?></button>
        <?php if ($vista === 'ingreso'): ?><a class="olvide" href="cuenta.php?vista=recuperar">Olvidé mi contraseña</a><?php endif; ?>
    </form>
<?php endif; ?>
</main>
</body></html>
