/*busca el formulario, los campos y los contenedores del html para usarlos en el script*/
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

/*guarda las dos opciones que permiten elegir si la actividad es planificada o realizada*/
const tipos = document.querySelectorAll('input[name="tipo"]');

/*busca los botones de guardar, cargar ejemplos y borrar todas las actividades*/
const guardar = formulario.querySelector("button");
const cargarDatos = document.querySelectorAll(".acciones button")[0];
const borrarTodo = document.querySelectorAll(".acciones button")[1];

/*guarda los filtros y el buscador para cambiar los registros que se muestran en la tabla*/
const filtroTipo = document.getElementById("filtro-tipo");
const filtroCategoria = document.getElementById("filtro-categoria");
const buscar = document.getElementById("buscar");

/*null indica que se crea una actividad nueva, al editar guarda el id de esa actividad*/
let editando = null;

/*combina la fecha actual en milisegundos y un valor aleatorio para identificar cada registro*/
function generarId() {
    return Date.now().toString(36) + Math.random().toString(36).slice(2);
}

/*separa una fecha dia/mes/año y la organiza como año-mes-dia para el calendario*/
function convertirFecha(fecha) {
    const partes = fecha.split("/");
    return partes[2] + "-" + partes[1] + "-" + partes[0];
}

/*organiza la fecha como dia/mes/año para mostrarla en la pagina*/
function mostrarFecha(fecha) {
    const partes = fecha.split("-");
    return partes[2] + "/" + partes[1] + "/" + partes[0];
}

/*obtiene el año, mes y dia de una fecha usando la hora local del navegador*/
function fechaLocal(fecha) {
    const anio = fecha.getFullYear();
    /*suma uno al mes porque empieza en cero y agrega un cero si falta una cifra*/
    const mes = String(fecha.getMonth() + 1).padStart(2, "0");
    const dia = String(fecha.getDate()).padStart(2, "0");

    return anio + "-" + mes + "-" + dia;
}

/*convierte las filas que ya vienen en el html en un arreglo de datos de ejemplo*/
const ejemplos = Array.from(tabla.querySelectorAll("tr")).map(fila => {
    const celdas = fila.querySelectorAll("td");
    const horario = celdas[1].textContent.trim().split("–");
    const textoPrioridad = celdas[2].querySelector("small");

    /*copia la celda y quita la prioridad de la copia para obtener solo el nombre*/
    const actividad = celdas[2].cloneNode(true);

    if (actividad.querySelector("small")) {
        actividad.querySelector("small").remove();
    }

    /*crea un objeto con los datos de cada celda de la fila*/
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

/*lee las actividades del navegador y convierte el texto guardado en un arreglo*/
let actividades = JSON.parse(localStorage.getItem("actividades"));

/*si no hay un arreglo guardado usa una copia de los ejemplos del html*/
if (!Array.isArray(actividades)) {
    actividades = [...ejemplos];
}

/*localStorage conserva los datos aunque se cierre la pagina, stringify los convierte en texto*/
function guardarDatos() {
    localStorage.setItem("actividades", JSON.stringify(actividades));
}

/*calcula cuantos minutos hay entre la hora de inicio y la hora final*/
function calcularDuracion() {
    if (inicio.value === "" || fin.value === "") {
        return 0;
    }

    /*separa las horas de los minutos y convierte cada parte en un numero*/
    const horaInicio = inicio.value.split(":").map(Number);
    const horaFin = fin.value.split(":").map(Number);

    /*pasa las dos horas a minutos para poder restarlas*/
    const minutosInicio = horaInicio[0] * 60 + horaInicio[1];
    const minutosFin = horaFin[0] * 60 + horaFin[1];

    return minutosFin - minutosInicio;
}

/*muestra la duracion o un aviso si el horario esta incompleto o es incorrecto*/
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

/*actualiza el texto de duracion cada vez que se cambia alguna de las horas*/
inicio.addEventListener("input", actualizarDuracion);
fin.addEventListener("input", actualizarDuracion);

/*valida los campos y guarda una actividad nueva o actualiza la que se esta editando*/
function guardarActividad() {

    /*revisa las validaciones del html como los campos obligatorios*/
    if (!formulario.reportValidity()) {
        return;
    }

    /*trim quita los espacios de los extremos para no guardar un nombre vacio*/
    if (nombre.value.trim() === "") {
        alert("Ingresa el nombre de la actividad");
        return;
    }

    /*la primera opcion es el mensaje de seleccionar y no una categoria valida*/
    if (categoria.selectedIndex === 0) {
        alert("Selecciona una categoría");
        return;
    }

    const minutos = calcularDuracion();

    /*no permite guardar una actividad con la hora final igual o anterior al inicio*/
    if (minutos <= 0) {
        alert("La hora final debe ser mayor que la inicial");
        return;
    }

    /*reune los valores del formulario en un objeto y conserva el id si se esta editando*/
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

    /*agrega un registro nuevo o busca su posicion para reemplazar el registro anterior*/
    if (editando === null) {
        actividades.push(actividad);
    } else {
        const posicion = actividades.findIndex(a => a.id === editando);

        if (posicion !== -1) {
            actividades[posicion] = actividad;
        }
    }

    /*muestra la semana de la actividad guardada y vuelve a dibujar la pagina*/
    semana.value = actividad.fecha;

    guardarDatos();
    limpiarFormulario();
    actualizarPagina();
}

/*ejecuta el guardado cuando se presiona el boton*/
guardar.addEventListener("click", guardarActividad);

/*evita que el envio del formulario recargue la pagina y guarda los datos con javascript*/
formulario.addEventListener("submit", function(evento) {
    evento.preventDefault();
    guardarActividad();
});

/*restablece los campos y deja el formulario listo para crear otra actividad*/
function limpiarFormulario() {
    formulario.reset();
    duracion.textContent = "Duración: —";
    fecha.value = semana.value;
    editando = null;
    guardar.textContent = "Guardar";
}

/*busca el lunes y el domingo de la fecha elegida en la barra del calendario*/
function obtenerSemana() {

    if (!semana.value) {
        semana.value = fechaLocal(new Date());
    }

    /*crea la fecha a medianoche usando la hora local*/
    const referencia = new Date(semana.value + "T00:00:00");

    const lunes = new Date(referencia);
    /*calcula cuantos dias hay que retroceder para llegar al lunes*/
    const diferencia = (referencia.getDay() + 6) % 7;

    lunes.setDate(referencia.getDate() - diferencia);

    const domingo = new Date(lunes);
    domingo.setDate(lunes.getDate() + 6);

    return {
        lunes: lunes,
        domingo: domingo
    };
}

/*muestra el rango de lunes a domingo al lado del calendario*/
function actualizarRango() {
    const fechas = obtenerSemana();

    rangoFechas.textContent =
        mostrarFecha(fechaLocal(fechas.lunes)) +
        " – " +
        mostrarFecha(fechaLocal(fechas.domingo));
}

/*selecciona las actividades de la semana y las ordena por fecha y hora de inicio*/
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

/*crea una etiqueta html y le asigna una clase y un texto si se reciben*/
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

/*crea las siete columnas de la agenda y coloca las actividades en su dia*/
function mostrarAgenda() {

    /*limpia la agenda anterior para no duplicar las actividades*/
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

    /*recorre los siete dias empezando por el lunes*/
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

        /*deja solamente los registros que coinciden con este dia*/
        const actividadesDia = registros.filter(actividad => {
            return actividad.fecha === fechaActual;
        });

        /*crea una tarjeta por actividad con la clase de su tipo, horario y nombre*/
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

/*crea una celda, la agrega a la fila y la devuelve para poder agregarle mas contenido*/
function agregarCelda(fila, texto) {
    const celda = crearElemento("td", "", texto);
    fila.appendChild(celda);
    return celda;
}

/*construye el listado con las actividades que cumplen los filtros seleccionados*/
function mostrarTabla() {

    /*borra las filas anteriores antes de mostrar los resultados*/
    tabla.innerHTML = "";

    const registros = actividadesSemana().filter(actividad => {

        const coincideTipo =
            filtroTipo.value === "Todos" ||
            actividad.tipo === filtroTipo.value;

        const coincideCategoria =
            filtroCategoria.value === "Todas" ||
            actividad.categoria === filtroCategoria.value;

        /*compara el nombre sin distinguir mayusculas y minusculas*/
        const coincideNombre = actividad.nombre.toLowerCase()
            .includes(buscar.value.toLowerCase().trim());

        /*la actividad se muestra solamente si cumple los tres filtros*/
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

        /*si tiene una prioridad la escribe debajo del nombre de la actividad*/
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

        /*crea el boton de editar y le pasa el id de la actividad de esta fila*/
        const celdaEditar = agregarCelda(fila, "");

        const botonEditar = crearElemento("button", "", "Editar");

        botonEditar.type = "button";

        botonEditar.addEventListener("click", function() {
            editarActividad(actividad.id);
        });

        celdaEditar.appendChild(botonEditar);

        /*crea el boton de eliminar para quitar la actividad de esta fila*/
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

    /*si no hay resultados muestra un mensaje que ocupa las ocho columnas*/
    if (registros.length === 0) {
        const fila = document.createElement("tr");
        const celda = crearElemento("td", "", "No hay actividades");

        celda.colSpan = 8;
        celda.style.textAlign = "center";

        fila.appendChild(celda);
        tabla.appendChild(fila);
    }
}

/*busca la actividad por su id y copia sus datos al formulario para modificarlos*/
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

    /*guarda el id para que el siguiente guardado actualice este registro*/
    editando = id;

    guardar.textContent = "Actualizar";

    actualizarDuracion();

    /*lleva la pantalla al formulario y deja el cursor en el campo del nombre*/
    formulario.scrollIntoView({
        behavior: "smooth"
    });

    nombre.focus();
}

/*pide confirmacion y conserva solamente las actividades con un id diferente*/
function eliminarActividad(id) {

    if (confirm("¿Deseas eliminar esta actividad?")) {

        actividades = actividades.filter(actividad => {
            return actividad.id !== id;
        });

        /*si se elimina la actividad que se estaba editando tambien limpia el formulario*/
        if (editando === id) {
            limpiarFormulario();
        }

        guardarDatos();
        actualizarPagina();
    }
}

/*vuelve a mostrar la tabla cuando se cambia un filtro o se escribe en el buscador*/
filtroTipo.addEventListener("change", mostrarTabla);

filtroCategoria.addEventListener("change", mostrarTabla);

buscar.addEventListener("input", mostrarTabla);

/*actualiza la agenda y el listado cuando se selecciona otra semana*/
semana.addEventListener("change", function() {

    if (editando === null) {
        fecha.value = semana.value;
    }

    actualizarPagina();
});

/*pide confirmacion antes de reemplazar los registros por los ejemplos del html*/
cargarDatos.addEventListener("click", function() {

    if (!confirm("¿Deseas reemplazar las actividades por los datos de ejemplo?")) {
        return;
    }

    /*copia cada ejemplo y le asigna un id nuevo*/
    actividades = ejemplos.map(actividad => {
        return {
            ...actividad,
            id: generarId()
        };
    });

    semana.value = "2026-11-26";

    /*quita los filtros para que se puedan ver todos los datos de ejemplo*/
    filtroTipo.selectedIndex = 0;
    filtroCategoria.selectedIndex = 0;
    buscar.value = "";

    guardarDatos();
    limpiarFormulario();
    actualizarPagina();
});

/*vacia el arreglo de actividades si el usuario confirma el borrado*/
borrarTodo.addEventListener("click", function() {

    if (confirm("¿Deseas eliminar todas las actividades?")) {

        actividades = [];

        guardarDatos();
        limpiarFormulario();
        actualizarPagina();
    }
});

/*reune las funciones que actualizan el rango de fechas, la agenda y la tabla*/
function actualizarPagina() {
    actualizarRango();
    mostrarAgenda();
    mostrarTabla();
}

/*al abrir la pagina coloca la fecha inicial, guarda los datos y muestra el contenido*/
fecha.value = semana.value;

guardarDatos();
actualizarPagina();
