// Presupuesto diario
const minutosPorHora = 60;
const minutosDelDia = 24 * minutosPorHora;

// Busca en el HTML el elemento que tiene este id.
function buscar(id) {
    return document.getElementById(id);
}

// Cada variable guarda un elemento del HTML. Por ejemplo, horasSueno.value
// es el valor escrito en el campo de horas de sueño.
const nombre = buscar("nombre");
const perfil = buscar("perfil");
const horasSueno = buscar("horas-sueno");
const fechaReferencia = buscar("semana-referencia");
const formulario = buscar("formulario-compromisos");
const campoCompromiso = buscar("compromiso");
const campoMinutos = buscar("minutos-compromiso");
const lista = buscar("lista-compromisos");

// Cálculo del presupuesto

function calcularMinutosDeSueno() {
    // El valor de un campo se lee como texto. Number lo convierte en número.
    let horas = Number(horasSueno.value);
    if (horas < 0) {
        horas = 0;
    }
    if (horas > 24) {
        horas = 24;
    }
    return Math.round(horas * minutosPorHora);
}

function sumarMinutosDeCompromisos() {
    // Cada fila guarda su número de minutos en data-minutos.
    // Recorremos las filas de una en una y sumamos esos valores.
    let minutosDeCompromisos = 0;
    for (const fila of lista.children) {
        const minutosDeLaFila = Number(fila.dataset.minutos);
        minutosDeCompromisos = minutosDeCompromisos + minutosDeLaFila;
    }
    return minutosDeCompromisos;
}

function convertirSaldoAHoras(saldo) {
    // Mostramos la duración sin signo. Math.floor toma las horas completas y % da el sobrante.
    const duracion = Math.abs(saldo);
    const horasEnteras = Math.floor(duracion / minutosPorHora);
    const minutosRestantes = duracion % minutosPorHora;
    const tiempo = `${horasEnteras} h ${minutosRestantes} min`;
    if (saldo < 0) {
        return tiempo + " de exceso";
    }
    return tiempo;
}

function actualizarSaldo() {
    // 1. Leemos los datos escritos en la página.
    const minutosDeSueno = calcularMinutosDeSueno();
    const minutosDeCompromisos = sumarMinutosDeCompromisos();

    // 2. Restamos del total del día los minutos ya ocupados.
    const minutosTrasDormir = minutosDelDia - minutosDeSueno;
    const saldo = minutosTrasDormir - minutosDeCompromisos;
    const minutosLibres = Math.max(0, saldo);

    // 3. Mostramos el saldo y el detalle en el cuadro verde.
    document.querySelector(".saldo-minutos").textContent = saldo + " min";
    buscar("saldo-horas").textContent = convertirSaldoAHoras(saldo);
    buscar("detalle-sueno").textContent = `Sueño ${minutosDeSueno} min`;
    buscar("detalle-compromisos").textContent = `Compromisos ${minutosDeCompromisos} min`;
    buscar("detalle-libre").textContent = `Libre ${minutosLibres} min`;

    // 4. Dibujamos la barra. El exceso se muestra en texto y la barra se llena.
    const compromisosEnBarra = Math.min(minutosDeCompromisos, minutosTrasDormir);
    document.querySelector(".saldo-sueno").style.flexGrow = minutosDeSueno;
    document.querySelector(".saldo-compromisos").style.flexGrow = compromisosEnBarra;
    document.querySelector(".saldo-libre").style.flexGrow = minutosLibres;
}

// Lista de compromisos

function agregarFila(descripcion, minutos) {
    // data-minutos guarda el valor que se sumará al calcular el saldo.
    const fila = document.createElement("div");
    fila.className = "fila-compromiso";
    fila.dataset.minutos = minutos;

    const texto = document.createElement("p");
    texto.textContent = descripcion + " · " + minutos + " min";

    const boton = document.createElement("button");
    boton.type = "button";
    boton.textContent = "Quitar";
    boton.setAttribute("aria-label", "Quitar " + descripcion);

    // Cada botón quita la fila a la que pertenece.
    function quitarFila() {
        fila.remove();
        actualizarSaldo();
        campoCompromiso.focus();
    }

    boton.addEventListener("click", quitarFila);
    fila.append(texto, boton);
    lista.append(fila);
}

function guardarCompromiso(evento) {
    // El formulario se maneja aquí, así que evitamos que el navegador recargue la página.
    evento.preventDefault();
    // trim quita los espacios del principio y del final del nombre.
    const descripcion = campoCompromiso.value.trim();
    if (descripcion === "") {
        campoCompromiso.value = "";
        campoCompromiso.reportValidity();
        return;
    }

    agregarFila(descripcion, Number(campoMinutos.value));
    formulario.reset();
    actualizarSaldo();
    campoCompromiso.focus();
}

function cargarEjemplo() {
    nombre.value = "Laura";
    perfil.value = "Estudia y trabaja";
    horasSueno.value = 7;
    lista.replaceChildren();
    agregarFila("Clases", 300);
    agregarFila("Trabajo de medio tiempo", 240);
    agregarFila("Transporte", 90);
    actualizarSaldo();
}

// Semana de referencia

function mostrarSemana() {
    const rango = buscar("rango-semana");
    if (fechaReferencia.value === "") {
        rango.textContent = "";
        return;
    }

    // getDay devuelve 0 para domingo y 1 para lunes.
    const fecha = new Date(fechaReferencia.value + "T12:00:00");
    const diaDeLaSemana = fecha.getDay();
    let diasDesdeLunes = diaDeLaSemana - 1;
    if (diaDeLaSemana === 0) {
        diasDesdeLunes = 6;
    }

    const lunes = new Date(fecha);
    lunes.setDate(fecha.getDate() - diasDesdeLunes);
    const domingo = new Date(lunes);
    domingo.setDate(lunes.getDate() + 6);

    const inicio = lunes.toLocaleDateString("es-CO");
    const fin = domingo.toLocaleDateString("es-CO");
    rango.textContent = inicio + " – " + fin;
}

// Datos guardados en el navegador

const clavePrioridades = "matias-prioridades";
const claveActividades = "matias-actividades";
const prioridadesIniciales = ["Estudio", "Bienestar"];
const minimoDePrioridades = 2;
const maximoDePrioridades = 4;

// El navegador conserva estas listas al recargar. Solo guarda texto, así que
// convertimos la lista a texto al guardarla y la recuperamos al abrir la página.
function leerLista(clave, listaInicial) {
    const textoGuardado = localStorage.getItem(clave);
    if (textoGuardado === null) {
        return listaInicial;
    }
    return JSON.parse(textoGuardado);
}

function guardarLista(clave, lista) {
    const texto = JSON.stringify(lista);
    localStorage.setItem(clave, texto);
}

const prioridades = leerLista(clavePrioridades, prioridadesIniciales);
const actividades = leerLista(claveActividades, []);

// Prioridades activas

const formularioPrioridades = buscar("formulario-prioridades");
const nuevaPrioridad = buscar("nombre-prioridad");
const listaPrioridades = buscar("lista-prioridades");
const mensajePrioridades = buscar("mensaje-prioridades");

function quitarPrioridad(posicion) {
    if (prioridades.length <= minimoDePrioridades) {
        mensajePrioridades.textContent = "Debes mantener al menos 2 prioridades activas.";
        return;
    }

    // Quitamos una prioridad en la posición del botón pulsado.
    prioridades.splice(posicion, 1);
    guardarLista(clavePrioridades, prioridades);
    mostrarPrioridades();
    mensajePrioridades.textContent = "Prioridad eliminada.";
    nuevaPrioridad.focus();
}

function mostrarPrioridades() {
    listaPrioridades.replaceChildren();
    for (let posicion = 0; posicion < prioridades.length; posicion++) {
        const prioridad = prioridades[posicion];
        const fila = document.createElement("div");
        fila.className = "fila-compromiso";

        const texto = document.createElement("p");
        texto.textContent = prioridad;

        const boton = document.createElement("button");
        boton.type = "button";
        boton.textContent = "Quitar";
        boton.setAttribute("aria-label", "Quitar " + prioridad);

        function alPulsarQuitar() {
            quitarPrioridad(posicion);
        }

        boton.addEventListener("click", alPulsarQuitar);
        fila.append(texto, boton);
        listaPrioridades.append(fila);
    }
}

function agregarPrioridad(evento) {
    evento.preventDefault();
    if (prioridades.length >= maximoDePrioridades) {
        mensajePrioridades.textContent = "Ya tienes 4 prioridades activas. Quita una para añadir otra.";
        return;
    }

    const prioridad = nuevaPrioridad.value.trim();
    if (prioridad === "") {
        mensajePrioridades.textContent = "Escribe el nombre de la prioridad.";
        return;
    }

    prioridades.push(prioridad);
    guardarLista(clavePrioridades, prioridades);
    formularioPrioridades.reset();
    mensajePrioridades.textContent = "Prioridad añadida.";
    mostrarPrioridades();
}

// Actividades del planificador

const formularioActividades = buscar("formulario-actividades");
const estadoActividad = buscar("estado-actividad");
const metaReduccion = buscar("meta-reduccion");
const avisoActividad = buscar("aviso-actividad");
const mensajeActividad = buscar("mensaje-actividad");
const listaActividades = buscar("lista-actividades");

function actualizarCampoMeta() {
    const quiereReducir = estadoActividad.value === "reducir";
    buscar("campo-meta").hidden = !quiereReducir;
    metaReduccion.disabled = !quiereReducir;
    metaReduccion.required = quiereReducir;
}

// El campo de hora entrega texto como "08:30". Lo convertimos en 510 minutos.
function convertirHoraAMinutos(hora) {
    const partes = hora.split(":");
    const horas = Number(partes[0]);
    const minutos = Number(partes[1]);
    return horas * minutosPorHora + minutos;
}

function buscarCruce(fecha, inicio, fin) {
    for (const actividad of actividades) {
        const mismaFecha = actividad.fecha === fecha;
        // 09:00–10:00 y 09:30–10:30 se cruzan. En cambio, si la segunda
        // empieza a las 10:00, puede guardarse justo después de la primera.
        const empiezaAntesDelFin = inicio < actividad.fin;
        const terminaDespuesDelInicio = fin > actividad.inicio;
        if (mismaFecha && empiezaAntesDelFin && terminaDespuesDelInicio) {
            return actividad;
        }
    }
    return null;
}

function mostrarActividades() {
    listaActividades.replaceChildren();
    for (const actividad of actividades) {
        const fila = document.createElement("p");
        fila.className = "fila-compromiso";
        fila.textContent = actividad.nombre + " · " + actividad.categoria + " · " +
            actividad.fecha + " · " + actividad.inicio + " a " + actividad.fin +
            " · " + actividad.duracion + " min";
        if (actividad.estado === "reducir") {
            fila.textContent += " · Meta: " + actividad.meta + " min";
        }
        listaActividades.append(fila);
    }
}

function guardarActividad(evento) {
    evento.preventDefault();
    limpiarMensajesDeActividad();

    // 1. Leemos y comprobamos los campos obligatorios.
    const nombreActividad = buscar("nombre-actividad").value.trim();
    const categoria = buscar("categoria-actividad").value.trim();
    const fecha = buscar("fecha-actividad").value;
    const inicio = buscar("hora-inicial").value;
    const fin = buscar("hora-final").value;

    const faltanDatos = nombreActividad === "" || categoria === "" ||
        fecha === "" || inicio === "" || fin === "";
    if (faltanDatos) {
        avisoActividad.textContent = "Completa el nombre, la fecha, las dos horas y la categoría.";
        return;
    }

    // 2. Calculamos la duración y revisamos si el horario está libre.
    const inicioEnMinutos = convertirHoraAMinutos(inicio);
    const finEnMinutos = convertirHoraAMinutos(fin);
    const duracion = finEnMinutos - inicioEnMinutos;
    if (duracion <= 0) {
        avisoActividad.textContent = "La hora final debe ser posterior a la inicial.";
        return;
    }

    const cruce = buscarCruce(fecha, inicio, fin);
    if (cruce !== null) {
        avisoActividad.textContent = "El horario se cruza con «" + cruce.nombre + "» (" +
            cruce.inicio + " a " + cruce.fin + ").";
        return;
    }

    // 3. Pedimos una meta solo si se seleccionó Reducir.
    const estado = estadoActividad.value;
    let meta = null;
    if (estado === "reducir") {
        if (metaReduccion.value === "" || !metaReduccion.checkValidity()) {
            avisoActividad.textContent = "Escribe una meta válida en minutos.";
            return;
        }
        meta = Number(metaReduccion.value);
    }

    // 4. Guardamos la actividad y actualizamos la lista visible.
    const actividad = {
        nombre: nombreActividad,
        categoria,
        fecha,
        inicio,
        fin,
        duracion,
        estado,
        meta
    };
    actividades.push(actividad);
    guardarLista(claveActividades, actividades);
    formularioActividades.reset();
    actualizarCampoMeta();
    mostrarActividades();
    mensajeActividad.textContent = "Actividad guardada.";
}

function limpiarMensajesDeActividad() {
    avisoActividad.textContent = "";
    mensajeActividad.textContent = "";
}

// Eventos e inicio de la página

function evitarEnvioDelPerfil(evento) {
    evento.preventDefault();
}

formulario.addEventListener("submit", guardarCompromiso);
nombre.form.addEventListener("submit", evitarEnvioDelPerfil);
horasSueno.addEventListener("input", actualizarSaldo);
fechaReferencia.addEventListener("change", mostrarSemana);
buscar("cargar-ejemplo").addEventListener("click", cargarEjemplo);
formularioPrioridades.addEventListener("submit", agregarPrioridad);
formularioActividades.addEventListener("submit", guardarActividad);
formularioActividades.addEventListener("input", limpiarMensajesDeActividad);
estadoActividad.addEventListener("change", actualizarCampoMeta);

actualizarSaldo();
mostrarSemana();
actualizarCampoMeta();
mostrarPrioridades();
mostrarActividades();
