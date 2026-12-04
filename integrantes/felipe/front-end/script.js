const formulario = document.querySelector(".panel form");
const nombre = document.getElementById("nombre");
const fecha = document.getElementById("fecha");
const inicio = document.getElementById("inicio");
const fin = document.getElementById("fin");
const categoria = document.getElementById("categoria");
const prioridad = document.getElementById("prioridad");
const duracion = document.querySelector(".duracion");
const semana = document.getElementById("semana");
const rangoFechas = document.querySelector(".barra strong");
const agenda = document.querySelector(".semana");
const tabla = document.querySelector("tbody");

const tipos = document.querySelectorAll('input[name="tipo"]');

const guardar = formulario.querySelector("button");
const cargarDatos = document.querySelectorAll(".acciones button")[0];
const borrarTodo = document.querySelectorAll(".acciones button")[1];

const filtroTipo = document.getElementById("filtro-tipo");
const filtroCategoria = document.getElementById("filtro-categoria");
const buscar = document.getElementById("buscar");

let editando = null;

function generarId() {
    return Date.now().toString(36) + Math.random().toString(36).slice(2);
}

function convertirFecha(fecha) {
    const partes = fecha.split("/");
    return partes[2] + "-" + partes[1] + "-" + partes[0];
}

function mostrarFecha(fecha) {
    const partes = fecha.split("-");
    return partes[2] + "/" + partes[1] + "/" + partes[0];
}

function fechaLocal(fecha) {
    const anio = fecha.getFullYear();
    const mes = String(fecha.getMonth() + 1).padStart(2, "0");
    const dia = String(fecha.getDate()).padStart(2, "0");

    return anio + "-" + mes + "-" + dia;
}

const ejemplos = Array.from(tabla.querySelectorAll("tr")).map(fila => {
    const celdas = fila.querySelectorAll("td");
    const horario = celdas[1].textContent.trim().split("–");
    const textoPrioridad = celdas[2].querySelector("small");

    const actividad = celdas[2].cloneNode(true);

    if (actividad.querySelector("small")) {
        actividad.querySelector("small").remove();
    }

    return {
        id: generarId(),
        fecha: convertirFecha(celdas[0].textContent.trim()),
        inicio: horario[0].trim(),
        fin: horario[1].trim(),
        nombre: actividad.textContent.trim(),
        categoria: celdas[3].textContent.trim(),
        tipo: celdas[4].textContent.trim(),
        minutos: Number(celdas[5].textContent),
        prioridad: textoPrioridad
            ? textoPrioridad.textContent.replace("↳", "").trim()
            : "Ninguna"
    };
});

let actividades = JSON.parse(localStorage.getItem("actividades"));

if (!Array.isArray(actividades)) {
    actividades = [...ejemplos];
}

function guardarDatos() {
    localStorage.setItem("actividades", JSON.stringify(actividades));
}

function calcularDuracion() {
    if (inicio.value === "" || fin.value === "") {
        return 0;
    }

    const horaInicio = inicio.value.split(":").map(Number);
    const horaFin = fin.value.split(":").map(Number);

    const minutosInicio = horaInicio[0] * 60 + horaInicio[1];
    const minutosFin = horaFin[0] * 60 + horaFin[1];

    return minutosFin - minutosInicio;
}

function actualizarDuracion() {
    const minutos = calcularDuracion();

    if (inicio.value === "" || fin.value === "") {
        duracion.textContent = "Duración: —";
    } else if (minutos <= 0) {
        duracion.textContent = "Horario incorrecto";
    } else {
        duracion.textContent = "Duración: " + minutos + " minutos";
    }
}

inicio.addEventListener("input", actualizarDuracion);
fin.addEventListener("input", actualizarDuracion);

function guardarActividad() {

    if (!formulario.reportValidity()) {
        return;
    }

    if (nombre.value.trim() === "") {
        alert("Ingresa el nombre de la actividad");
        return;
    }

    if (categoria.selectedIndex === 0) {
        alert("Selecciona una categoría");
        return;
    }

    const minutos = calcularDuracion();

    if (minutos <= 0) {
        alert("La hora final debe ser mayor que la inicial");
        return;
    }

    const actividad = {
        id: editando === null ? generarId() : editando,
        nombre: nombre.value.trim(),
        fecha: fecha.value,
        inicio: inicio.value,
        fin: fin.value,
        categoria: categoria.value,
        prioridad: prioridad.value,
        tipo: tipos[0].checked ? "Planificado" : "Realizado",
        minutos: minutos
    };

    if (editando === null) {
        actividades.push(actividad);
    } else {
        const posicion = actividades.findIndex(a => a.id === editando);

        if (posicion !== -1) {
            actividades[posicion] = actividad;
        }
    }

    semana.value = actividad.fecha;

    guardarDatos();
    limpiarFormulario();
    actualizarPagina();
}

guardar.addEventListener("click", guardarActividad);

formulario.addEventListener("submit", function(evento) {
    evento.preventDefault();
    guardarActividad();
});

function limpiarFormulario() {
    formulario.reset();
    duracion.textContent = "Duración: —";
    fecha.value = semana.value;
    editando = null;
    guardar.textContent = "Guardar";
}

function obtenerSemana() {

    if (!semana.value) {
        semana.value = fechaLocal(new Date());
    }

    const referencia = new Date(semana.value + "T00:00:00");

    const lunes = new Date(referencia);
    const diferencia = (referencia.getDay() + 6) % 7;

    lunes.setDate(referencia.getDate() - diferencia);

    const domingo = new Date(lunes);
    domingo.setDate(lunes.getDate() + 6);

    return {
        lunes: lunes,
        domingo: domingo
    };
}

function actualizarRango() {
    const fechas = obtenerSemana();

    rangoFechas.textContent =
        mostrarFecha(fechaLocal(fechas.lunes)) +
        " – " +
        mostrarFecha(fechaLocal(fechas.domingo));
}

function actividadesSemana() {
    const fechas = obtenerSemana();

    const lunes = fechaLocal(fechas.lunes);
    const domingo = fechaLocal(fechas.domingo);

    return actividades.filter(actividad => {
        return actividad.fecha >= lunes &&
               actividad.fecha <= domingo;
    }).sort((a, b) => {
        return a.fecha.localeCompare(b.fecha) ||
               a.inicio.localeCompare(b.inicio);
    });
}

function crearElemento(etiqueta, clase, texto) {
    const elemento = document.createElement(etiqueta);

    if (clase) {
        elemento.className = clase;
    }

    if (texto !== undefined) {
        elemento.textContent = texto;
    }

    return elemento;
}

function mostrarAgenda() {

    agenda.innerHTML = "";

    const fechas = obtenerSemana();

    const dias = [
        "Lun",
        "Mar",
        "Mié",
        "Jue",
        "Vie",
        "Sáb",
        "Dom"
    ];

    const registros = actividadesSemana();

    for (let i = 0; i < 7; i++) {

        const fechaDia = new Date(fechas.lunes);

        fechaDia.setDate(fechas.lunes.getDate() + i);

        const fechaActual = fechaLocal(fechaDia);

        const contenedor = crearElemento("div", "dia");

        const titulo = crearElemento(
            "h3",
            "",
            dias[i] + " " + fechaDia.getDate()
        );

        contenedor.appendChild(titulo);

        const actividadesDia = registros.filter(actividad => {
            return actividad.fecha === fechaActual;
        });

        actividadesDia.forEach(actividad => {

            const evento = crearElemento(
                "div",
                "evento " + actividad.tipo.toLowerCase()
            );

            const horario = crearElemento(
                "strong",
                "",
                actividad.inicio + "–" + actividad.fin
            );

            const texto = crearElemento(
                "span",
                "",
                actividad.nombre
            );

            evento.appendChild(horario);
            evento.appendChild(texto);

            contenedor.appendChild(evento);
        });

        agenda.appendChild(contenedor);
    }
}

function agregarCelda(fila, texto) {
    const celda = crearElemento("td", "", texto);
    fila.appendChild(celda);
    return celda;
}

function mostrarTabla() {

    tabla.innerHTML = "";

    const registros = actividadesSemana().filter(actividad => {

        const coincideTipo =
            filtroTipo.value === "Todos" ||
            actividad.tipo === filtroTipo.value;

        const coincideCategoria =
            filtroCategoria.value === "Todas" ||
            actividad.categoria === filtroCategoria.value;

        const coincideNombre = actividad.nombre.toLowerCase()
            .includes(buscar.value.toLowerCase().trim());

        return coincideTipo && coincideCategoria && coincideNombre;
    });

    registros.forEach(actividad => {

        const fila = document.createElement("tr");

        agregarCelda(fila, mostrarFecha(actividad.fecha));

        agregarCelda(
            fila,
            actividad.inicio + "–" + actividad.fin
        );

        const celdaActividad = agregarCelda(
            fila,
            actividad.nombre
        );

        if (actividad.prioridad !== "Ninguna") {
            const texto = crearElemento(
                "small",
                "",
                "↳ " + actividad.prioridad
            );

            celdaActividad.appendChild(texto);
        }

        const celdaCategoria = agregarCelda(fila, "");

        const etiqueta = crearElemento(
            "span",
            "etiqueta",
            actividad.categoria
        );

        celdaCategoria.appendChild(etiqueta);

        agregarCelda(fila, actividad.tipo);
        agregarCelda(fila, actividad.minutos);

        const celdaEditar = agregarCelda(fila, "");

        const botonEditar = crearElemento("button", "", "Editar");

        botonEditar.type = "button";

        botonEditar.addEventListener("click", function() {
            editarActividad(actividad.id);
        });

        celdaEditar.appendChild(botonEditar);

        const celdaEliminar = agregarCelda(fila, "");

        const botonEliminar = crearElemento(
            "button",
            "eliminar",
            "×"
        );

        botonEliminar.type = "button";
        botonEliminar.setAttribute("aria-label", "Eliminar actividad");

        botonEliminar.addEventListener("click", function() {
            eliminarActividad(actividad.id);
        });

        celdaEliminar.appendChild(botonEliminar);

        tabla.appendChild(fila);
    });

    if (registros.length === 0) {
        const fila = document.createElement("tr");
        const celda = crearElemento("td", "", "No hay actividades");

        celda.colSpan = 8;
        celda.style.textAlign = "center";

        fila.appendChild(celda);
        tabla.appendChild(fila);
    }
}

function editarActividad(id) {

    const actividad = actividades.find(a => a.id === id);

    if (!actividad) {
        return;
    }

    nombre.value = actividad.nombre;
    fecha.value = actividad.fecha;
    inicio.value = actividad.inicio;
    fin.value = actividad.fin;
    categoria.value = actividad.categoria;
    prioridad.value = actividad.prioridad;

    tipos[0].checked = actividad.tipo === "Planificado";
    tipos[1].checked = actividad.tipo === "Realizado";

    editando = id;

    guardar.textContent = "Actualizar";

    actualizarDuracion();

    formulario.scrollIntoView({
        behavior: "smooth"
    });

    nombre.focus();
}

function eliminarActividad(id) {

    if (confirm("¿Deseas eliminar esta actividad?")) {

        actividades = actividades.filter(actividad => {
            return actividad.id !== id;
        });

        if (editando === id) {
            limpiarFormulario();
        }

        guardarDatos();
        actualizarPagina();
    }
}

filtroTipo.addEventListener("change", mostrarTabla);

filtroCategoria.addEventListener("change", mostrarTabla);

buscar.addEventListener("input", mostrarTabla);

semana.addEventListener("change", function() {

    if (editando === null) {
        fecha.value = semana.value;
    }

    actualizarPagina();
});

cargarDatos.addEventListener("click", function() {

    if (!confirm("¿Deseas reemplazar las actividades por los datos de ejemplo?")) {
        return;
    }

    actividades = ejemplos.map(actividad => {
        return {
            ...actividad,
            id: generarId()
        };
    });

    semana.value = "2026-11-26";

    filtroTipo.selectedIndex = 0;
    filtroCategoria.selectedIndex = 0;
    buscar.value = "";

    guardarDatos();
    limpiarFormulario();
    actualizarPagina();
});

borrarTodo.addEventListener("click", function() {

    if (confirm("¿Deseas eliminar todas las actividades?")) {

        actividades = [];

        guardarDatos();
        limpiarFormulario();
        actualizarPagina();
    }
});

function actualizarPagina() {
    actualizarRango();
    mostrarAgenda();
    mostrarTabla();
}

fecha.value = semana.value;

guardarDatos();
actualizarPagina();