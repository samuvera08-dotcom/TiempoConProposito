-- Tiempo con Propósito | XAMPP con MariaDB 10.4
-- Importar completo en phpMyAdmin. Sirve para una base vacía o para la
-- versión original de cinco tablas. La reimportación conserva las filas.
-- Las cuentas de la aplicación deben comprobar el propietario antes de cada operación.


CREATE DATABASE IF NOT EXISTS planificador_estudio
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE planificador_estudio;

CREATE TABLE IF NOT EXISTS usuario (
    us_id BIGINT NOT NULL AUTO_INCREMENT,
    us_nombre VARCHAR(100) NOT NULL,
    us_apellido VARCHAR(100) NOT NULL,
    PRIMARY KEY (us_id)
) ENGINE=InnoDB;

-- Los perfiles anteriores siguen siendo válidos sin credenciales.
ALTER TABLE usuario
    ADD COLUMN IF NOT EXISTS us_correo VARCHAR(254) NULL,
    ADD COLUMN IF NOT EXISTS us_clave_hash VARCHAR(255) NULL,
    ADD COLUMN IF NOT EXISTS us_recuperacion_hash CHAR(64) CHARACTER SET ascii COLLATE ascii_bin NULL,
    ADD COLUMN IF NOT EXISTS us_version_sesion BIGINT UNSIGNED NOT NULL DEFAULT 1,
    ADD UNIQUE INDEX IF NOT EXISTS uq_usuario_correo (us_correo);

CREATE TABLE IF NOT EXISTS evento (
    ev_id BIGINT NOT NULL AUTO_INCREMENT,
    ev_titulo VARCHAR(150) NOT NULL,
    ev_descripcion VARCHAR(255),
    ev_hora_inicio TIME NOT NULL,
    ev_hora_fin TIME NOT NULL,
    ev_fecha DATE NOT NULL,
    us_id BIGINT NOT NULL,
    PRIMARY KEY (ev_id),
    CONSTRAINT fk_evento_usuario
        FOREIGN KEY (us_id) REFERENCES usuario (us_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS materia (
    mat_id BIGINT NOT NULL AUTO_INCREMENT,
    mat_nombre VARCHAR(100) NOT NULL,
    mat_descripcion VARCHAR(255),
    us_id BIGINT NOT NULL,
    PRIMARY KEY (mat_id),
    CONSTRAINT fk_materia_usuario
        FOREIGN KEY (us_id) REFERENCES usuario (us_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS plan_estudio (
    p_id BIGINT NOT NULL AUTO_INCREMENT,
    p_fecha_inicio DATE NOT NULL,
    p_fecha_limite DATE NOT NULL,
    p_prioridad VARCHAR(30) NOT NULL,
    p_estado VARCHAR(30) NOT NULL,
    mat_id BIGINT NOT NULL,
    PRIMARY KEY (p_id),
    CONSTRAINT fk_plan_estudio_materia
        FOREIGN KEY (mat_id) REFERENCES materia (mat_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS sesion_estudio (
    ses_id BIGINT NOT NULL AUTO_INCREMENT,
    ses_tema VARCHAR(150) NOT NULL,
    ses_estado VARCHAR(30) NOT NULL,
    p_id BIGINT NOT NULL,
    ev_id BIGINT NOT NULL,
    PRIMARY KEY (ses_id),
    CONSTRAINT fk_sesion_estudio_plan_estudio
        FOREIGN KEY (p_id) REFERENCES plan_estudio (p_id),
    CONSTRAINT fk_sesion_estudio_evento
        FOREIGN KEY (ev_id) REFERENCES evento (ev_id)
) ENGINE=InnoDB;

-- 1. Tiempo y disponibilidad

CREATE TABLE IF NOT EXISTS area_tiempo (
    area_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    PRIMARY KEY (area_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    UNIQUE (us_id, nombre)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS presupuesto_semanal (
    presupuesto_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    semana_inicio DATE NOT NULL,
    minutos_disponibles INT UNSIGNED NOT NULL,
    PRIMARY KEY (presupuesto_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    UNIQUE (us_id, semana_inicio),
    CHECK (minutos_disponibles <= 10080)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS asignacion_area (
    asignacion_id BIGINT NOT NULL AUTO_INCREMENT,
    presupuesto_id BIGINT NOT NULL,
    area_id BIGINT NOT NULL,
    minutos_previstos INT UNSIGNED NOT NULL,
    PRIMARY KEY (asignacion_id),
    FOREIGN KEY (presupuesto_id) REFERENCES presupuesto_semanal (presupuesto_id),
    FOREIGN KEY (area_id) REFERENCES area_tiempo (area_id),
    UNIQUE (presupuesto_id, area_id),
    CHECK (minutos_previstos <= 10080)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS franja_disponibilidad (
    franja_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    dia_semana INT UNSIGNED NOT NULL,
    hora_inicio TIME NOT NULL,
    hora_fin TIME NOT NULL,
    PRIMARY KEY (franja_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    CHECK (dia_semana BETWEEN 1 AND 7),
    CHECK (hora_fin > hora_inicio)
) ENGINE=InnoDB;

-- 2. Materias y contenido

CREATE TABLE IF NOT EXISTS tema (
    tema_id BIGINT NOT NULL AUTO_INCREMENT,
    mat_id BIGINT NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT NULL,
    PRIMARY KEY (tema_id),
    FOREIGN KEY (mat_id) REFERENCES materia (mat_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS recurso_estudio (
    recurso_id BIGINT NOT NULL AUTO_INCREMENT,
    mat_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    ubicacion VARCHAR(500) NOT NULL,
    PRIMARY KEY (recurso_id),
    FOREIGN KEY (mat_id) REFERENCES materia (mat_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS evaluacion (
    evaluacion_id BIGINT NOT NULL AUTO_INCREMENT,
    mat_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    fecha DATE NOT NULL,
    descripcion TEXT NULL,
    PRIMARY KEY (evaluacion_id),
    FOREIGN KEY (mat_id) REFERENCES materia (mat_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS apunte (
    apunte_id BIGINT NOT NULL AUTO_INCREMENT,
    mat_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    contenido TEXT NOT NULL,
    PRIMARY KEY (apunte_id),
    FOREIGN KEY (mat_id) REFERENCES materia (mat_id)
) ENGINE=InnoDB;

-- 3. Planes y prioridades

CREATE TABLE IF NOT EXISTS objetivo_plan (
    objetivo_id BIGINT NOT NULL AUTO_INCREMENT,
    p_id BIGINT NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    PRIMARY KEY (objetivo_id),
    FOREIGN KEY (p_id) REFERENCES plan_estudio (p_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tarea (
    tarea_id BIGINT NOT NULL AUTO_INCREMENT,
    p_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    prioridad VARCHAR(30) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    fecha_limite DATE NULL,
    PRIMARY KEY (tarea_id),
    FOREIGN KEY (p_id) REFERENCES plan_estudio (p_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS subtarea (
    subtarea_id BIGINT NOT NULL AUTO_INCREMENT,
    tarea_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    PRIMARY KEY (subtarea_id),
    FOREIGN KEY (tarea_id) REFERENCES tarea (tarea_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS entregable (
    entregable_id BIGINT NOT NULL AUTO_INCREMENT,
    p_id BIGINT NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    fecha_entrega DATE NOT NULL,
    estado VARCHAR(30) NOT NULL,
    PRIMARY KEY (entregable_id),
    FOREIGN KEY (p_id) REFERENCES plan_estudio (p_id)
) ENGINE=InnoDB;

-- 4. Agenda y actividades

CREATE TABLE IF NOT EXISTS categoria_evento (
    categoria_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    PRIMARY KEY (categoria_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    UNIQUE (us_id, nombre)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS recordatorio (
    recordatorio_id BIGINT NOT NULL AUTO_INCREMENT,
    ev_id BIGINT NOT NULL,
    minutos_antes INT UNSIGNED NOT NULL,
    PRIMARY KEY (recordatorio_id),
    FOREIGN KEY (ev_id) REFERENCES evento (ev_id),
    UNIQUE (ev_id, minutos_antes)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS regla_repeticion (
    regla_id BIGINT NOT NULL AUTO_INCREMENT,
    ev_id BIGINT NOT NULL,
    frecuencia VARCHAR(12) NOT NULL,
    intervalo INT UNSIGNED NOT NULL,
    fecha_fin DATE NULL,
    PRIMARY KEY (regla_id),
    FOREIGN KEY (ev_id) REFERENCES evento (ev_id),
    UNIQUE (ev_id),
    CHECK (frecuencia IN ('diaria', 'semanal', 'mensual', 'anual')),
    CHECK (intervalo > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS lugar_estudio (
    lugar_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    nombre VARCHAR(150) NOT NULL,
    ubicacion VARCHAR(255) NULL,
    PRIMARY KEY (lugar_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id)
) ENGINE=InnoDB;

-- 5. Sesiones y revisión

CREATE TABLE IF NOT EXISTS metodo_estudio (
    metodo_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    instrucciones TEXT NULL,
    PRIMARY KEY (metodo_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    UNIQUE (us_id, nombre)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS interrupcion (
    interrupcion_id BIGINT NOT NULL AUTO_INCREMENT,
    ses_id BIGINT NOT NULL,
    motivo VARCHAR(255) NOT NULL,
    minutos INT UNSIGNED NOT NULL,
    PRIMARY KEY (interrupcion_id),
    FOREIGN KEY (ses_id) REFERENCES sesion_estudio (ses_id),
    CHECK (minutos > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS revision_semanal (
    revision_id BIGINT NOT NULL AUTO_INCREMENT,
    us_id BIGINT NOT NULL,
    semana_inicio DATE NOT NULL,
    balance TEXT NOT NULL,
    PRIMARY KEY (revision_id),
    FOREIGN KEY (us_id) REFERENCES usuario (us_id),
    UNIQUE (us_id, semana_inicio)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS accion_mejora (
    accion_id BIGINT NOT NULL AUTO_INCREMENT,
    revision_id BIGINT NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    fecha_objetivo DATE NULL,
    PRIMARY KEY (accion_id),
    FOREIGN KEY (revision_id) REFERENCES revision_semanal (revision_id)
) ENGINE=InnoDB;

-- Enlaces opcionales para que sigan siendo válidos los eventos y sesiones existentes.

ALTER TABLE evento
    ADD COLUMN IF NOT EXISTS area_id BIGINT NULL,
    ADD COLUMN IF NOT EXISTS categoria_id BIGINT NULL,
    ADD COLUMN IF NOT EXISTS lugar_id BIGINT NULL,
    ADD FOREIGN KEY IF NOT EXISTS fk_evento_area_id (area_id) REFERENCES area_tiempo (area_id) ON DELETE SET NULL,
    ADD FOREIGN KEY IF NOT EXISTS fk_evento_categoria_id (categoria_id) REFERENCES categoria_evento (categoria_id) ON DELETE SET NULL,
    ADD FOREIGN KEY IF NOT EXISTS fk_evento_lugar_id (lugar_id) REFERENCES lugar_estudio (lugar_id) ON DELETE SET NULL;

ALTER TABLE sesion_estudio
    ADD COLUMN IF NOT EXISTS metodo_id BIGINT NULL,
    ADD COLUMN IF NOT EXISTS minutos_reales INT UNSIGNED NULL,
    ADD FOREIGN KEY IF NOT EXISTS fk_sesion_estudio_metodo_id (metodo_id) REFERENCES metodo_estudio (metodo_id) ON DELETE SET NULL;

-- Procedimientos CRUD. Consultar con NULL lista las filas, y con un ID devuelve una.
-- Actualizar recibe el ID seguido de todos los campos editables. Eliminar recibe solo el ID.
-- Ejemplo (ejecutar por separado): CALL PreTiempo_crear_usuario('Ana', 'Vera');
-- SET @usuario_nuevo = LAST_INSERT_ID();
-- CALL PreTiempo_consultar_usuario(@usuario_nuevo);
-- CALL PreTiempo_actualizar_usuario(@usuario_nuevo, 'Ana', 'Díaz');
-- CALL PreTiempo_eliminar_usuario(@usuario_nuevo);

-- Integrante 1 | PreTiempo | Presupuesto de tiempo

-- usuario

CREATE OR REPLACE PROCEDURE PreTiempo_crear_usuario(
    IN v_us_nombre VARCHAR(100),
    IN v_us_apellido VARCHAR(100)
)
SQL SECURITY INVOKER
INSERT INTO usuario (us_nombre, us_apellido)
VALUES (v_us_nombre, v_us_apellido);

CREATE OR REPLACE PROCEDURE PreTiempo_consultar_usuario(
    IN v_us_id BIGINT
)
SQL SECURITY INVOKER
SELECT us_id, us_nombre, us_apellido FROM usuario
WHERE v_us_id IS NULL OR us_id = v_us_id
ORDER BY us_id;

CREATE OR REPLACE PROCEDURE PreTiempo_actualizar_usuario(
    IN v_us_id BIGINT,
    IN v_us_nombre VARCHAR(100),
    IN v_us_apellido VARCHAR(100)
)
SQL SECURITY INVOKER
UPDATE usuario
SET us_nombre = v_us_nombre,
    us_apellido = v_us_apellido
WHERE us_id = v_us_id;

CREATE OR REPLACE PROCEDURE PreTiempo_eliminar_usuario(
    IN v_us_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM usuario
WHERE us_id = v_us_id;

-- Acceso a la cuenta. PHP verifica la contraseña y mantiene la sesión.
CREATE OR REPLACE PROCEDURE PreTiempo_registrar_cuenta(
    IN nombre VARCHAR(100), IN apellido VARCHAR(100), IN correo VARCHAR(254),
    IN clave_hash VARCHAR(255), IN recuperacion_hash CHAR(64)
)
SQL SECURITY INVOKER
INSERT INTO usuario (us_nombre, us_apellido, us_correo, us_clave_hash, us_recuperacion_hash)
VALUES (nombre, apellido, correo, clave_hash, recuperacion_hash);

CREATE OR REPLACE PROCEDURE PreTiempo_acceso_por_correo(IN correo VARCHAR(254))
SQL SECURITY INVOKER
SELECT us_id, us_clave_hash, us_version_sesion FROM usuario WHERE us_correo = correo;

CREATE OR REPLACE PROCEDURE PreTiempo_restablecer_clave(
    IN correo VARCHAR(254), IN codigo_actual CHAR(64),
    IN clave_nueva VARCHAR(255), IN codigo_nuevo CHAR(64)
)
SQL SECURITY INVOKER
UPDATE usuario
SET us_clave_hash = clave_nueva, us_recuperacion_hash = codigo_nuevo,
    us_version_sesion = us_version_sesion + 1
WHERE us_correo = correo AND us_recuperacion_hash = codigo_actual;

CREATE OR REPLACE PROCEDURE PreTiempo_panel_usuario(IN usuario_id BIGINT, IN version_actual BIGINT UNSIGNED)
SQL SECURITY INVOKER
SELECT u.us_nombre, u.us_apellido,
    (SELECT COUNT(*) FROM materia m WHERE m.us_id = u.us_id) AS materias,
    (SELECT COUNT(*) FROM plan_estudio p JOIN materia m ON m.mat_id = p.mat_id
        WHERE m.us_id = u.us_id) AS planes,
    (SELECT COUNT(*) FROM evento e WHERE e.us_id = u.us_id AND
        TIMESTAMP(e.ev_fecha, e.ev_hora_fin) >= NOW()) AS eventos_pendientes,
    (SELECT COALESCE(SUM(s.minutos_reales), 0) FROM sesion_estudio s
        JOIN evento e ON e.ev_id = s.ev_id JOIN plan_estudio p ON p.p_id = s.p_id
        JOIN materia m ON m.mat_id = p.mat_id
        WHERE e.us_id = u.us_id AND m.us_id = u.us_id) AS minutos_estudiados
FROM usuario u WHERE u.us_id = usuario_id AND u.us_version_sesion = version_actual;

-- area_tiempo

CREATE OR REPLACE PROCEDURE PreTiempo_crear_area_tiempo(
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(100)
)
SQL SECURITY INVOKER
INSERT INTO area_tiempo (us_id, nombre)
VALUES (v_us_id, v_nombre);

CREATE OR REPLACE PROCEDURE PreTiempo_consultar_area_tiempo(
    IN v_area_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM area_tiempo
WHERE v_area_id IS NULL OR area_id = v_area_id
ORDER BY area_id;

CREATE OR REPLACE PROCEDURE PreTiempo_actualizar_area_tiempo(
    IN v_area_id BIGINT,
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(100)
)
SQL SECURITY INVOKER
UPDATE area_tiempo
SET us_id = v_us_id,
    nombre = v_nombre
WHERE area_id = v_area_id;

CREATE OR REPLACE PROCEDURE PreTiempo_eliminar_area_tiempo(
    IN v_area_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM area_tiempo
WHERE area_id = v_area_id;

-- presupuesto_semanal

CREATE OR REPLACE PROCEDURE PreTiempo_crear_presupuesto_semanal(
    IN v_us_id BIGINT,
    IN v_semana_inicio DATE,
    IN v_minutos_disponibles INT UNSIGNED
)
SQL SECURITY INVOKER
INSERT INTO presupuesto_semanal (us_id, semana_inicio, minutos_disponibles)
VALUES (v_us_id, v_semana_inicio, v_minutos_disponibles);

CREATE OR REPLACE PROCEDURE PreTiempo_consultar_presupuesto_semanal(
    IN v_presupuesto_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM presupuesto_semanal
WHERE v_presupuesto_id IS NULL OR presupuesto_id = v_presupuesto_id
ORDER BY presupuesto_id;

CREATE OR REPLACE PROCEDURE PreTiempo_actualizar_presupuesto_semanal(
    IN v_presupuesto_id BIGINT,
    IN v_us_id BIGINT,
    IN v_semana_inicio DATE,
    IN v_minutos_disponibles INT UNSIGNED
)
SQL SECURITY INVOKER
UPDATE presupuesto_semanal
SET us_id = v_us_id,
    semana_inicio = v_semana_inicio,
    minutos_disponibles = v_minutos_disponibles
WHERE presupuesto_id = v_presupuesto_id;

CREATE OR REPLACE PROCEDURE PreTiempo_eliminar_presupuesto_semanal(
    IN v_presupuesto_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM presupuesto_semanal
WHERE presupuesto_id = v_presupuesto_id;

-- asignacion_area

CREATE OR REPLACE PROCEDURE PreTiempo_crear_asignacion_area(
    IN v_presupuesto_id BIGINT,
    IN v_area_id BIGINT,
    IN v_minutos_previstos INT UNSIGNED
)
SQL SECURITY INVOKER
INSERT INTO asignacion_area (presupuesto_id, area_id, minutos_previstos)
VALUES (v_presupuesto_id, v_area_id, v_minutos_previstos);

CREATE OR REPLACE PROCEDURE PreTiempo_consultar_asignacion_area(
    IN v_asignacion_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM asignacion_area
WHERE v_asignacion_id IS NULL OR asignacion_id = v_asignacion_id
ORDER BY asignacion_id;

CREATE OR REPLACE PROCEDURE PreTiempo_actualizar_asignacion_area(
    IN v_asignacion_id BIGINT,
    IN v_presupuesto_id BIGINT,
    IN v_area_id BIGINT,
    IN v_minutos_previstos INT UNSIGNED
)
SQL SECURITY INVOKER
UPDATE asignacion_area
SET presupuesto_id = v_presupuesto_id,
    area_id = v_area_id,
    minutos_previstos = v_minutos_previstos
WHERE asignacion_id = v_asignacion_id;

CREATE OR REPLACE PROCEDURE PreTiempo_eliminar_asignacion_area(
    IN v_asignacion_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM asignacion_area
WHERE asignacion_id = v_asignacion_id;

-- franja_disponibilidad

CREATE OR REPLACE PROCEDURE PreTiempo_crear_franja_disponibilidad(
    IN v_us_id BIGINT,
    IN v_dia_semana INT UNSIGNED,
    IN v_hora_inicio TIME,
    IN v_hora_fin TIME
)
SQL SECURITY INVOKER
INSERT INTO franja_disponibilidad (us_id, dia_semana, hora_inicio, hora_fin)
VALUES (v_us_id, v_dia_semana, v_hora_inicio, v_hora_fin);

CREATE OR REPLACE PROCEDURE PreTiempo_consultar_franja_disponibilidad(
    IN v_franja_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM franja_disponibilidad
WHERE v_franja_id IS NULL OR franja_id = v_franja_id
ORDER BY franja_id;

CREATE OR REPLACE PROCEDURE PreTiempo_actualizar_franja_disponibilidad(
    IN v_franja_id BIGINT,
    IN v_us_id BIGINT,
    IN v_dia_semana INT UNSIGNED,
    IN v_hora_inicio TIME,
    IN v_hora_fin TIME
)
SQL SECURITY INVOKER
UPDATE franja_disponibilidad
SET us_id = v_us_id,
    dia_semana = v_dia_semana,
    hora_inicio = v_hora_inicio,
    hora_fin = v_hora_fin
WHERE franja_id = v_franja_id;

CREATE OR REPLACE PROCEDURE PreTiempo_eliminar_franja_disponibilidad(
    IN v_franja_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM franja_disponibilidad
WHERE franja_id = v_franja_id;

-- Integrante 2 | MatContenido | Materias y contenido

-- materia

CREATE OR REPLACE PROCEDURE MatContenido_crear_materia(
    IN v_mat_nombre VARCHAR(100),
    IN v_mat_descripcion VARCHAR(255),
    IN v_us_id BIGINT
)
SQL SECURITY INVOKER
INSERT INTO materia (mat_nombre, mat_descripcion, us_id)
VALUES (v_mat_nombre, v_mat_descripcion, v_us_id);

CREATE OR REPLACE PROCEDURE MatContenido_consultar_materia(
    IN v_mat_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM materia
WHERE v_mat_id IS NULL OR mat_id = v_mat_id
ORDER BY mat_id;

CREATE OR REPLACE PROCEDURE MatContenido_actualizar_materia(
    IN v_mat_id BIGINT,
    IN v_mat_nombre VARCHAR(100),
    IN v_mat_descripcion VARCHAR(255),
    IN v_us_id BIGINT
)
SQL SECURITY INVOKER
UPDATE materia
SET mat_nombre = v_mat_nombre,
    mat_descripcion = v_mat_descripcion,
    us_id = v_us_id
WHERE mat_id = v_mat_id;

CREATE OR REPLACE PROCEDURE MatContenido_eliminar_materia(
    IN v_mat_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM materia
WHERE mat_id = v_mat_id;

-- tema

CREATE OR REPLACE PROCEDURE MatContenido_crear_tema(
    IN v_mat_id BIGINT,
    IN v_nombre VARCHAR(150),
    IN v_descripcion TEXT
)
SQL SECURITY INVOKER
INSERT INTO tema (mat_id, nombre, descripcion)
VALUES (v_mat_id, v_nombre, v_descripcion);

CREATE OR REPLACE PROCEDURE MatContenido_consultar_tema(
    IN v_tema_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM tema
WHERE v_tema_id IS NULL OR tema_id = v_tema_id
ORDER BY tema_id;

CREATE OR REPLACE PROCEDURE MatContenido_actualizar_tema(
    IN v_tema_id BIGINT,
    IN v_mat_id BIGINT,
    IN v_nombre VARCHAR(150),
    IN v_descripcion TEXT
)
SQL SECURITY INVOKER
UPDATE tema
SET mat_id = v_mat_id,
    nombre = v_nombre,
    descripcion = v_descripcion
WHERE tema_id = v_tema_id;

CREATE OR REPLACE PROCEDURE MatContenido_eliminar_tema(
    IN v_tema_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM tema
WHERE tema_id = v_tema_id;

-- recurso_estudio

CREATE OR REPLACE PROCEDURE MatContenido_crear_recurso_estudio(
    IN v_mat_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_ubicacion VARCHAR(500)
)
SQL SECURITY INVOKER
INSERT INTO recurso_estudio (mat_id, titulo, ubicacion)
VALUES (v_mat_id, v_titulo, v_ubicacion);

CREATE OR REPLACE PROCEDURE MatContenido_consultar_recurso_estudio(
    IN v_recurso_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM recurso_estudio
WHERE v_recurso_id IS NULL OR recurso_id = v_recurso_id
ORDER BY recurso_id;

CREATE OR REPLACE PROCEDURE MatContenido_actualizar_recurso_estudio(
    IN v_recurso_id BIGINT,
    IN v_mat_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_ubicacion VARCHAR(500)
)
SQL SECURITY INVOKER
UPDATE recurso_estudio
SET mat_id = v_mat_id,
    titulo = v_titulo,
    ubicacion = v_ubicacion
WHERE recurso_id = v_recurso_id;

CREATE OR REPLACE PROCEDURE MatContenido_eliminar_recurso_estudio(
    IN v_recurso_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM recurso_estudio
WHERE recurso_id = v_recurso_id;

-- evaluacion

CREATE OR REPLACE PROCEDURE MatContenido_crear_evaluacion(
    IN v_mat_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_fecha DATE,
    IN v_descripcion TEXT
)
SQL SECURITY INVOKER
INSERT INTO evaluacion (mat_id, titulo, fecha, descripcion)
VALUES (v_mat_id, v_titulo, v_fecha, v_descripcion);

CREATE OR REPLACE PROCEDURE MatContenido_consultar_evaluacion(
    IN v_evaluacion_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM evaluacion
WHERE v_evaluacion_id IS NULL OR evaluacion_id = v_evaluacion_id
ORDER BY evaluacion_id;

CREATE OR REPLACE PROCEDURE MatContenido_actualizar_evaluacion(
    IN v_evaluacion_id BIGINT,
    IN v_mat_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_fecha DATE,
    IN v_descripcion TEXT
)
SQL SECURITY INVOKER
UPDATE evaluacion
SET mat_id = v_mat_id,
    titulo = v_titulo,
    fecha = v_fecha,
    descripcion = v_descripcion
WHERE evaluacion_id = v_evaluacion_id;

CREATE OR REPLACE PROCEDURE MatContenido_eliminar_evaluacion(
    IN v_evaluacion_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM evaluacion
WHERE evaluacion_id = v_evaluacion_id;

-- apunte

CREATE OR REPLACE PROCEDURE MatContenido_crear_apunte(
    IN v_mat_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_contenido TEXT
)
SQL SECURITY INVOKER
INSERT INTO apunte (mat_id, titulo, contenido)
VALUES (v_mat_id, v_titulo, v_contenido);

CREATE OR REPLACE PROCEDURE MatContenido_consultar_apunte(
    IN v_apunte_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM apunte
WHERE v_apunte_id IS NULL OR apunte_id = v_apunte_id
ORDER BY apunte_id;

CREATE OR REPLACE PROCEDURE MatContenido_actualizar_apunte(
    IN v_apunte_id BIGINT,
    IN v_mat_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_contenido TEXT
)
SQL SECURITY INVOKER
UPDATE apunte
SET mat_id = v_mat_id,
    titulo = v_titulo,
    contenido = v_contenido
WHERE apunte_id = v_apunte_id;

CREATE OR REPLACE PROCEDURE MatContenido_eliminar_apunte(
    IN v_apunte_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM apunte
WHERE apunte_id = v_apunte_id;

-- Integrante 3 | PlanEstudio | Planes y prioridades

-- plan_estudio

CREATE OR REPLACE PROCEDURE PlanEstudio_crear_plan_estudio(
    IN v_p_fecha_inicio DATE,
    IN v_p_fecha_limite DATE,
    IN v_p_prioridad VARCHAR(30),
    IN v_p_estado VARCHAR(30),
    IN v_mat_id BIGINT
)
SQL SECURITY INVOKER
INSERT INTO plan_estudio (p_fecha_inicio, p_fecha_limite, p_prioridad, p_estado, mat_id)
VALUES (v_p_fecha_inicio, v_p_fecha_limite, v_p_prioridad, v_p_estado, v_mat_id);

CREATE OR REPLACE PROCEDURE PlanEstudio_consultar_plan_estudio(
    IN v_p_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM plan_estudio
WHERE v_p_id IS NULL OR p_id = v_p_id
ORDER BY p_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_actualizar_plan_estudio(
    IN v_p_id BIGINT,
    IN v_p_fecha_inicio DATE,
    IN v_p_fecha_limite DATE,
    IN v_p_prioridad VARCHAR(30),
    IN v_p_estado VARCHAR(30),
    IN v_mat_id BIGINT
)
SQL SECURITY INVOKER
UPDATE plan_estudio
SET p_fecha_inicio = v_p_fecha_inicio,
    p_fecha_limite = v_p_fecha_limite,
    p_prioridad = v_p_prioridad,
    p_estado = v_p_estado,
    mat_id = v_mat_id
WHERE p_id = v_p_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_eliminar_plan_estudio(
    IN v_p_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM plan_estudio
WHERE p_id = v_p_id;

-- objetivo_plan

CREATE OR REPLACE PROCEDURE PlanEstudio_crear_objetivo_plan(
    IN v_p_id BIGINT,
    IN v_descripcion VARCHAR(255),
    IN v_estado VARCHAR(30)
)
SQL SECURITY INVOKER
INSERT INTO objetivo_plan (p_id, descripcion, estado)
VALUES (v_p_id, v_descripcion, v_estado);

CREATE OR REPLACE PROCEDURE PlanEstudio_consultar_objetivo_plan(
    IN v_objetivo_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM objetivo_plan
WHERE v_objetivo_id IS NULL OR objetivo_id = v_objetivo_id
ORDER BY objetivo_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_actualizar_objetivo_plan(
    IN v_objetivo_id BIGINT,
    IN v_p_id BIGINT,
    IN v_descripcion VARCHAR(255),
    IN v_estado VARCHAR(30)
)
SQL SECURITY INVOKER
UPDATE objetivo_plan
SET p_id = v_p_id,
    descripcion = v_descripcion,
    estado = v_estado
WHERE objetivo_id = v_objetivo_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_eliminar_objetivo_plan(
    IN v_objetivo_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM objetivo_plan
WHERE objetivo_id = v_objetivo_id;

-- tarea

CREATE OR REPLACE PROCEDURE PlanEstudio_crear_tarea(
    IN v_p_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_prioridad VARCHAR(30),
    IN v_estado VARCHAR(30),
    IN v_fecha_limite DATE
)
SQL SECURITY INVOKER
INSERT INTO tarea (p_id, titulo, prioridad, estado, fecha_limite)
VALUES (v_p_id, v_titulo, v_prioridad, v_estado, v_fecha_limite);

CREATE OR REPLACE PROCEDURE PlanEstudio_consultar_tarea(
    IN v_tarea_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM tarea
WHERE v_tarea_id IS NULL OR tarea_id = v_tarea_id
ORDER BY tarea_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_actualizar_tarea(
    IN v_tarea_id BIGINT,
    IN v_p_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_prioridad VARCHAR(30),
    IN v_estado VARCHAR(30),
    IN v_fecha_limite DATE
)
SQL SECURITY INVOKER
UPDATE tarea
SET p_id = v_p_id,
    titulo = v_titulo,
    prioridad = v_prioridad,
    estado = v_estado,
    fecha_limite = v_fecha_limite
WHERE tarea_id = v_tarea_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_eliminar_tarea(
    IN v_tarea_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM tarea
WHERE tarea_id = v_tarea_id;

-- subtarea

CREATE OR REPLACE PROCEDURE PlanEstudio_crear_subtarea(
    IN v_tarea_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_estado VARCHAR(30)
)
SQL SECURITY INVOKER
INSERT INTO subtarea (tarea_id, titulo, estado)
VALUES (v_tarea_id, v_titulo, v_estado);

CREATE OR REPLACE PROCEDURE PlanEstudio_consultar_subtarea(
    IN v_subtarea_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM subtarea
WHERE v_subtarea_id IS NULL OR subtarea_id = v_subtarea_id
ORDER BY subtarea_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_actualizar_subtarea(
    IN v_subtarea_id BIGINT,
    IN v_tarea_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_estado VARCHAR(30)
)
SQL SECURITY INVOKER
UPDATE subtarea
SET tarea_id = v_tarea_id,
    titulo = v_titulo,
    estado = v_estado
WHERE subtarea_id = v_subtarea_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_eliminar_subtarea(
    IN v_subtarea_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM subtarea
WHERE subtarea_id = v_subtarea_id;

-- entregable

CREATE OR REPLACE PROCEDURE PlanEstudio_crear_entregable(
    IN v_p_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_fecha_entrega DATE,
    IN v_estado VARCHAR(30)
)
SQL SECURITY INVOKER
INSERT INTO entregable (p_id, titulo, fecha_entrega, estado)
VALUES (v_p_id, v_titulo, v_fecha_entrega, v_estado);

CREATE OR REPLACE PROCEDURE PlanEstudio_consultar_entregable(
    IN v_entregable_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM entregable
WHERE v_entregable_id IS NULL OR entregable_id = v_entregable_id
ORDER BY entregable_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_actualizar_entregable(
    IN v_entregable_id BIGINT,
    IN v_p_id BIGINT,
    IN v_titulo VARCHAR(150),
    IN v_fecha_entrega DATE,
    IN v_estado VARCHAR(30)
)
SQL SECURITY INVOKER
UPDATE entregable
SET p_id = v_p_id,
    titulo = v_titulo,
    fecha_entrega = v_fecha_entrega,
    estado = v_estado
WHERE entregable_id = v_entregable_id;

CREATE OR REPLACE PROCEDURE PlanEstudio_eliminar_entregable(
    IN v_entregable_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM entregable
WHERE entregable_id = v_entregable_id;

-- Integrante 4 | AgendaAct | Agenda y actividades

-- evento

CREATE OR REPLACE PROCEDURE AgendaAct_crear_evento(
    IN v_ev_titulo VARCHAR(150),
    IN v_ev_descripcion VARCHAR(255),
    IN v_ev_hora_inicio TIME,
    IN v_ev_hora_fin TIME,
    IN v_ev_fecha DATE,
    IN v_us_id BIGINT,
    IN v_area_id BIGINT,
    IN v_categoria_id BIGINT,
    IN v_lugar_id BIGINT
)
SQL SECURITY INVOKER
INSERT INTO evento (ev_titulo, ev_descripcion, ev_hora_inicio, ev_hora_fin, ev_fecha, us_id, area_id, categoria_id, lugar_id)
VALUES (v_ev_titulo, v_ev_descripcion, v_ev_hora_inicio, v_ev_hora_fin, v_ev_fecha, v_us_id, v_area_id, v_categoria_id, v_lugar_id);

CREATE OR REPLACE PROCEDURE AgendaAct_consultar_evento(
    IN v_ev_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM evento
WHERE v_ev_id IS NULL OR ev_id = v_ev_id
ORDER BY ev_id;

CREATE OR REPLACE PROCEDURE AgendaAct_actualizar_evento(
    IN v_ev_id BIGINT,
    IN v_ev_titulo VARCHAR(150),
    IN v_ev_descripcion VARCHAR(255),
    IN v_ev_hora_inicio TIME,
    IN v_ev_hora_fin TIME,
    IN v_ev_fecha DATE,
    IN v_us_id BIGINT,
    IN v_area_id BIGINT,
    IN v_categoria_id BIGINT,
    IN v_lugar_id BIGINT
)
SQL SECURITY INVOKER
UPDATE evento
SET ev_titulo = v_ev_titulo,
    ev_descripcion = v_ev_descripcion,
    ev_hora_inicio = v_ev_hora_inicio,
    ev_hora_fin = v_ev_hora_fin,
    ev_fecha = v_ev_fecha,
    us_id = v_us_id,
    area_id = v_area_id,
    categoria_id = v_categoria_id,
    lugar_id = v_lugar_id
WHERE ev_id = v_ev_id;

CREATE OR REPLACE PROCEDURE AgendaAct_eliminar_evento(
    IN v_ev_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM evento
WHERE ev_id = v_ev_id;

-- categoria_evento

CREATE OR REPLACE PROCEDURE AgendaAct_crear_categoria_evento(
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(100)
)
SQL SECURITY INVOKER
INSERT INTO categoria_evento (us_id, nombre)
VALUES (v_us_id, v_nombre);

CREATE OR REPLACE PROCEDURE AgendaAct_consultar_categoria_evento(
    IN v_categoria_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM categoria_evento
WHERE v_categoria_id IS NULL OR categoria_id = v_categoria_id
ORDER BY categoria_id;

CREATE OR REPLACE PROCEDURE AgendaAct_actualizar_categoria_evento(
    IN v_categoria_id BIGINT,
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(100)
)
SQL SECURITY INVOKER
UPDATE categoria_evento
SET us_id = v_us_id,
    nombre = v_nombre
WHERE categoria_id = v_categoria_id;

CREATE OR REPLACE PROCEDURE AgendaAct_eliminar_categoria_evento(
    IN v_categoria_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM categoria_evento
WHERE categoria_id = v_categoria_id;

-- recordatorio

CREATE OR REPLACE PROCEDURE AgendaAct_crear_recordatorio(
    IN v_ev_id BIGINT,
    IN v_minutos_antes INT UNSIGNED
)
SQL SECURITY INVOKER
INSERT INTO recordatorio (ev_id, minutos_antes)
VALUES (v_ev_id, v_minutos_antes);

CREATE OR REPLACE PROCEDURE AgendaAct_consultar_recordatorio(
    IN v_recordatorio_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM recordatorio
WHERE v_recordatorio_id IS NULL OR recordatorio_id = v_recordatorio_id
ORDER BY recordatorio_id;

CREATE OR REPLACE PROCEDURE AgendaAct_actualizar_recordatorio(
    IN v_recordatorio_id BIGINT,
    IN v_ev_id BIGINT,
    IN v_minutos_antes INT UNSIGNED
)
SQL SECURITY INVOKER
UPDATE recordatorio
SET ev_id = v_ev_id,
    minutos_antes = v_minutos_antes
WHERE recordatorio_id = v_recordatorio_id;

CREATE OR REPLACE PROCEDURE AgendaAct_eliminar_recordatorio(
    IN v_recordatorio_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM recordatorio
WHERE recordatorio_id = v_recordatorio_id;

-- regla_repeticion

CREATE OR REPLACE PROCEDURE AgendaAct_crear_regla_repeticion(
    IN v_ev_id BIGINT,
    IN v_frecuencia VARCHAR(12),
    IN v_intervalo INT UNSIGNED,
    IN v_fecha_fin DATE
)
SQL SECURITY INVOKER
INSERT INTO regla_repeticion (ev_id, frecuencia, intervalo, fecha_fin)
VALUES (v_ev_id, v_frecuencia, v_intervalo, v_fecha_fin);

CREATE OR REPLACE PROCEDURE AgendaAct_consultar_regla_repeticion(
    IN v_regla_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM regla_repeticion
WHERE v_regla_id IS NULL OR regla_id = v_regla_id
ORDER BY regla_id;

CREATE OR REPLACE PROCEDURE AgendaAct_actualizar_regla_repeticion(
    IN v_regla_id BIGINT,
    IN v_ev_id BIGINT,
    IN v_frecuencia VARCHAR(12),
    IN v_intervalo INT UNSIGNED,
    IN v_fecha_fin DATE
)
SQL SECURITY INVOKER
UPDATE regla_repeticion
SET ev_id = v_ev_id,
    frecuencia = v_frecuencia,
    intervalo = v_intervalo,
    fecha_fin = v_fecha_fin
WHERE regla_id = v_regla_id;

CREATE OR REPLACE PROCEDURE AgendaAct_eliminar_regla_repeticion(
    IN v_regla_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM regla_repeticion
WHERE regla_id = v_regla_id;

-- lugar_estudio

CREATE OR REPLACE PROCEDURE AgendaAct_crear_lugar_estudio(
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(150),
    IN v_ubicacion VARCHAR(255)
)
SQL SECURITY INVOKER
INSERT INTO lugar_estudio (us_id, nombre, ubicacion)
VALUES (v_us_id, v_nombre, v_ubicacion);

CREATE OR REPLACE PROCEDURE AgendaAct_consultar_lugar_estudio(
    IN v_lugar_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM lugar_estudio
WHERE v_lugar_id IS NULL OR lugar_id = v_lugar_id
ORDER BY lugar_id;

CREATE OR REPLACE PROCEDURE AgendaAct_actualizar_lugar_estudio(
    IN v_lugar_id BIGINT,
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(150),
    IN v_ubicacion VARCHAR(255)
)
SQL SECURITY INVOKER
UPDATE lugar_estudio
SET us_id = v_us_id,
    nombre = v_nombre,
    ubicacion = v_ubicacion
WHERE lugar_id = v_lugar_id;

CREATE OR REPLACE PROCEDURE AgendaAct_eliminar_lugar_estudio(
    IN v_lugar_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM lugar_estudio
WHERE lugar_id = v_lugar_id;

-- Integrante 5 | RevEstudio | Sesiones, auditoría y revisión

-- sesion_estudio

CREATE OR REPLACE PROCEDURE RevEstudio_crear_sesion_estudio(
    IN v_ses_tema VARCHAR(150),
    IN v_ses_estado VARCHAR(30),
    IN v_p_id BIGINT,
    IN v_ev_id BIGINT,
    IN v_metodo_id BIGINT,
    IN v_minutos_reales INT UNSIGNED
)
SQL SECURITY INVOKER
INSERT INTO sesion_estudio (ses_tema, ses_estado, p_id, ev_id, metodo_id, minutos_reales)
VALUES (v_ses_tema, v_ses_estado, v_p_id, v_ev_id, v_metodo_id, v_minutos_reales);

CREATE OR REPLACE PROCEDURE RevEstudio_consultar_sesion_estudio(
    IN v_ses_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM sesion_estudio
WHERE v_ses_id IS NULL OR ses_id = v_ses_id
ORDER BY ses_id;

CREATE OR REPLACE PROCEDURE RevEstudio_actualizar_sesion_estudio(
    IN v_ses_id BIGINT,
    IN v_ses_tema VARCHAR(150),
    IN v_ses_estado VARCHAR(30),
    IN v_p_id BIGINT,
    IN v_ev_id BIGINT,
    IN v_metodo_id BIGINT,
    IN v_minutos_reales INT UNSIGNED
)
SQL SECURITY INVOKER
UPDATE sesion_estudio
SET ses_tema = v_ses_tema,
    ses_estado = v_ses_estado,
    p_id = v_p_id,
    ev_id = v_ev_id,
    metodo_id = v_metodo_id,
    minutos_reales = v_minutos_reales
WHERE ses_id = v_ses_id;

CREATE OR REPLACE PROCEDURE RevEstudio_eliminar_sesion_estudio(
    IN v_ses_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM sesion_estudio
WHERE ses_id = v_ses_id;

-- metodo_estudio

CREATE OR REPLACE PROCEDURE RevEstudio_crear_metodo_estudio(
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(100),
    IN v_instrucciones TEXT
)
SQL SECURITY INVOKER
INSERT INTO metodo_estudio (us_id, nombre, instrucciones)
VALUES (v_us_id, v_nombre, v_instrucciones);

CREATE OR REPLACE PROCEDURE RevEstudio_consultar_metodo_estudio(
    IN v_metodo_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM metodo_estudio
WHERE v_metodo_id IS NULL OR metodo_id = v_metodo_id
ORDER BY metodo_id;

CREATE OR REPLACE PROCEDURE RevEstudio_actualizar_metodo_estudio(
    IN v_metodo_id BIGINT,
    IN v_us_id BIGINT,
    IN v_nombre VARCHAR(100),
    IN v_instrucciones TEXT
)
SQL SECURITY INVOKER
UPDATE metodo_estudio
SET us_id = v_us_id,
    nombre = v_nombre,
    instrucciones = v_instrucciones
WHERE metodo_id = v_metodo_id;

CREATE OR REPLACE PROCEDURE RevEstudio_eliminar_metodo_estudio(
    IN v_metodo_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM metodo_estudio
WHERE metodo_id = v_metodo_id;

-- interrupcion

CREATE OR REPLACE PROCEDURE RevEstudio_crear_interrupcion(
    IN v_ses_id BIGINT,
    IN v_motivo VARCHAR(255),
    IN v_minutos INT UNSIGNED
)
SQL SECURITY INVOKER
INSERT INTO interrupcion (ses_id, motivo, minutos)
VALUES (v_ses_id, v_motivo, v_minutos);

CREATE OR REPLACE PROCEDURE RevEstudio_consultar_interrupcion(
    IN v_interrupcion_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM interrupcion
WHERE v_interrupcion_id IS NULL OR interrupcion_id = v_interrupcion_id
ORDER BY interrupcion_id;

CREATE OR REPLACE PROCEDURE RevEstudio_actualizar_interrupcion(
    IN v_interrupcion_id BIGINT,
    IN v_ses_id BIGINT,
    IN v_motivo VARCHAR(255),
    IN v_minutos INT UNSIGNED
)
SQL SECURITY INVOKER
UPDATE interrupcion
SET ses_id = v_ses_id,
    motivo = v_motivo,
    minutos = v_minutos
WHERE interrupcion_id = v_interrupcion_id;

CREATE OR REPLACE PROCEDURE RevEstudio_eliminar_interrupcion(
    IN v_interrupcion_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM interrupcion
WHERE interrupcion_id = v_interrupcion_id;

-- revision_semanal

CREATE OR REPLACE PROCEDURE RevEstudio_crear_revision_semanal(
    IN v_us_id BIGINT,
    IN v_semana_inicio DATE,
    IN v_balance TEXT
)
SQL SECURITY INVOKER
INSERT INTO revision_semanal (us_id, semana_inicio, balance)
VALUES (v_us_id, v_semana_inicio, v_balance);

CREATE OR REPLACE PROCEDURE RevEstudio_consultar_revision_semanal(
    IN v_revision_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM revision_semanal
WHERE v_revision_id IS NULL OR revision_id = v_revision_id
ORDER BY revision_id;

CREATE OR REPLACE PROCEDURE RevEstudio_actualizar_revision_semanal(
    IN v_revision_id BIGINT,
    IN v_us_id BIGINT,
    IN v_semana_inicio DATE,
    IN v_balance TEXT
)
SQL SECURITY INVOKER
UPDATE revision_semanal
SET us_id = v_us_id,
    semana_inicio = v_semana_inicio,
    balance = v_balance
WHERE revision_id = v_revision_id;

CREATE OR REPLACE PROCEDURE RevEstudio_eliminar_revision_semanal(
    IN v_revision_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM revision_semanal
WHERE revision_id = v_revision_id;

-- accion_mejora

CREATE OR REPLACE PROCEDURE RevEstudio_crear_accion_mejora(
    IN v_revision_id BIGINT,
    IN v_descripcion VARCHAR(255),
    IN v_estado VARCHAR(30),
    IN v_fecha_objetivo DATE
)
SQL SECURITY INVOKER
INSERT INTO accion_mejora (revision_id, descripcion, estado, fecha_objetivo)
VALUES (v_revision_id, v_descripcion, v_estado, v_fecha_objetivo);

CREATE OR REPLACE PROCEDURE RevEstudio_consultar_accion_mejora(
    IN v_accion_id BIGINT
)
SQL SECURITY INVOKER
SELECT * FROM accion_mejora
WHERE v_accion_id IS NULL OR accion_id = v_accion_id
ORDER BY accion_id;

CREATE OR REPLACE PROCEDURE RevEstudio_actualizar_accion_mejora(
    IN v_accion_id BIGINT,
    IN v_revision_id BIGINT,
    IN v_descripcion VARCHAR(255),
    IN v_estado VARCHAR(30),
    IN v_fecha_objetivo DATE
)
SQL SECURITY INVOKER
UPDATE accion_mejora
SET revision_id = v_revision_id,
    descripcion = v_descripcion,
    estado = v_estado,
    fecha_objetivo = v_fecha_objetivo
WHERE accion_id = v_accion_id;

CREATE OR REPLACE PROCEDURE RevEstudio_eliminar_accion_mejora(
    IN v_accion_id BIGINT
)
SQL SECURITY INVOKER
DELETE FROM accion_mejora
WHERE accion_id = v_accion_id;

-- Retira los nombres de la versión anterior después de crear los nuevos procedimientos.
DROP PROCEDURE IF EXISTS crear_usuario;
DROP PROCEDURE IF EXISTS consultar_usuario;
DROP PROCEDURE IF EXISTS actualizar_usuario;
DROP PROCEDURE IF EXISTS eliminar_usuario;
DROP PROCEDURE IF EXISTS crear_area_tiempo;
DROP PROCEDURE IF EXISTS consultar_area_tiempo;
DROP PROCEDURE IF EXISTS actualizar_area_tiempo;
DROP PROCEDURE IF EXISTS eliminar_area_tiempo;
DROP PROCEDURE IF EXISTS crear_presupuesto_semanal;
DROP PROCEDURE IF EXISTS consultar_presupuesto_semanal;
DROP PROCEDURE IF EXISTS actualizar_presupuesto_semanal;
DROP PROCEDURE IF EXISTS eliminar_presupuesto_semanal;
DROP PROCEDURE IF EXISTS crear_asignacion_area;
DROP PROCEDURE IF EXISTS consultar_asignacion_area;
DROP PROCEDURE IF EXISTS actualizar_asignacion_area;
DROP PROCEDURE IF EXISTS eliminar_asignacion_area;
DROP PROCEDURE IF EXISTS crear_franja_disponibilidad;
DROP PROCEDURE IF EXISTS consultar_franja_disponibilidad;
DROP PROCEDURE IF EXISTS actualizar_franja_disponibilidad;
DROP PROCEDURE IF EXISTS eliminar_franja_disponibilidad;
DROP PROCEDURE IF EXISTS crear_materia;
DROP PROCEDURE IF EXISTS consultar_materia;
DROP PROCEDURE IF EXISTS actualizar_materia;
DROP PROCEDURE IF EXISTS eliminar_materia;
DROP PROCEDURE IF EXISTS crear_tema;
DROP PROCEDURE IF EXISTS consultar_tema;
DROP PROCEDURE IF EXISTS actualizar_tema;
DROP PROCEDURE IF EXISTS eliminar_tema;
DROP PROCEDURE IF EXISTS crear_recurso_estudio;
DROP PROCEDURE IF EXISTS consultar_recurso_estudio;
DROP PROCEDURE IF EXISTS actualizar_recurso_estudio;
DROP PROCEDURE IF EXISTS eliminar_recurso_estudio;
DROP PROCEDURE IF EXISTS crear_evaluacion;
DROP PROCEDURE IF EXISTS consultar_evaluacion;
DROP PROCEDURE IF EXISTS actualizar_evaluacion;
DROP PROCEDURE IF EXISTS eliminar_evaluacion;
DROP PROCEDURE IF EXISTS crear_apunte;
DROP PROCEDURE IF EXISTS consultar_apunte;
DROP PROCEDURE IF EXISTS actualizar_apunte;
DROP PROCEDURE IF EXISTS eliminar_apunte;
DROP PROCEDURE IF EXISTS crear_plan_estudio;
DROP PROCEDURE IF EXISTS consultar_plan_estudio;
DROP PROCEDURE IF EXISTS actualizar_plan_estudio;
DROP PROCEDURE IF EXISTS eliminar_plan_estudio;
DROP PROCEDURE IF EXISTS crear_objetivo_plan;
DROP PROCEDURE IF EXISTS consultar_objetivo_plan;
DROP PROCEDURE IF EXISTS actualizar_objetivo_plan;
DROP PROCEDURE IF EXISTS eliminar_objetivo_plan;
DROP PROCEDURE IF EXISTS crear_tarea;
DROP PROCEDURE IF EXISTS consultar_tarea;
DROP PROCEDURE IF EXISTS actualizar_tarea;
DROP PROCEDURE IF EXISTS eliminar_tarea;
DROP PROCEDURE IF EXISTS crear_subtarea;
DROP PROCEDURE IF EXISTS consultar_subtarea;
DROP PROCEDURE IF EXISTS actualizar_subtarea;
DROP PROCEDURE IF EXISTS eliminar_subtarea;
DROP PROCEDURE IF EXISTS crear_entregable;
DROP PROCEDURE IF EXISTS consultar_entregable;
DROP PROCEDURE IF EXISTS actualizar_entregable;
DROP PROCEDURE IF EXISTS eliminar_entregable;
DROP PROCEDURE IF EXISTS crear_evento;
DROP PROCEDURE IF EXISTS consultar_evento;
DROP PROCEDURE IF EXISTS actualizar_evento;
DROP PROCEDURE IF EXISTS eliminar_evento;
DROP PROCEDURE IF EXISTS crear_categoria_evento;
DROP PROCEDURE IF EXISTS consultar_categoria_evento;
DROP PROCEDURE IF EXISTS actualizar_categoria_evento;
DROP PROCEDURE IF EXISTS eliminar_categoria_evento;
DROP PROCEDURE IF EXISTS crear_recordatorio;
DROP PROCEDURE IF EXISTS consultar_recordatorio;
DROP PROCEDURE IF EXISTS actualizar_recordatorio;
DROP PROCEDURE IF EXISTS eliminar_recordatorio;
DROP PROCEDURE IF EXISTS crear_regla_repeticion;
DROP PROCEDURE IF EXISTS consultar_regla_repeticion;
DROP PROCEDURE IF EXISTS actualizar_regla_repeticion;
DROP PROCEDURE IF EXISTS eliminar_regla_repeticion;
DROP PROCEDURE IF EXISTS crear_lugar_estudio;
DROP PROCEDURE IF EXISTS consultar_lugar_estudio;
DROP PROCEDURE IF EXISTS actualizar_lugar_estudio;
DROP PROCEDURE IF EXISTS eliminar_lugar_estudio;
DROP PROCEDURE IF EXISTS crear_sesion_estudio;
DROP PROCEDURE IF EXISTS consultar_sesion_estudio;
DROP PROCEDURE IF EXISTS actualizar_sesion_estudio;
DROP PROCEDURE IF EXISTS eliminar_sesion_estudio;
DROP PROCEDURE IF EXISTS crear_metodo_estudio;
DROP PROCEDURE IF EXISTS consultar_metodo_estudio;
DROP PROCEDURE IF EXISTS actualizar_metodo_estudio;
DROP PROCEDURE IF EXISTS eliminar_metodo_estudio;
DROP PROCEDURE IF EXISTS crear_interrupcion;
DROP PROCEDURE IF EXISTS consultar_interrupcion;
DROP PROCEDURE IF EXISTS actualizar_interrupcion;
DROP PROCEDURE IF EXISTS eliminar_interrupcion;
DROP PROCEDURE IF EXISTS crear_revision_semanal;
DROP PROCEDURE IF EXISTS consultar_revision_semanal;
DROP PROCEDURE IF EXISTS actualizar_revision_semanal;
DROP PROCEDURE IF EXISTS eliminar_revision_semanal;
DROP PROCEDURE IF EXISTS crear_accion_mejora;
DROP PROCEDURE IF EXISTS consultar_accion_mejora;
DROP PROCEDURE IF EXISTS actualizar_accion_mejora;
DROP PROCEDURE IF EXISTS eliminar_accion_mejora;
