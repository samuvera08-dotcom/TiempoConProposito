"use strict";

(() => { /*Ayuda a detectar errores comunes*/

    /*busca un elemento por el id() en el html y lo guarda en la constante del ismo nombre*/
    const semana = document.getElementById("semana");
    const reflexion = document.getElementById("reflexion");
    const estado = document.getElementById("estado-guardado");
    const aviso = document.getElementById("aviso");
        /*guarda la constante en el local storeage esto es un espacio en el navegador que guarda los elementos asi cierre la pagina*/
    const claveReflexiones = "reflexionesSemanales";
    /*declara la funcion para despues llamarla*/
    function datosEjemplo() {
        /*Crea un arreglo*/
        const registros = [
            ["2026-11-23", "18:00", "20:00", "Maquetar HTML", "Académica", "Proyecto Front-End", "Planificado", 120],
            ["2026-11-23", "18:30", "20:00", "Maquetar HTML", "Académica", "Proyecto Front-End", "Realizado", 90],
            ["2026-11-23", "21:00", "22:30", "Redes sociales", "Ocio", "Ninguna", "Realizado", 90],
            ["2026-11-24", "07:00", "08:00", "Gimnasio", "Salud", "Hacer ejercicio", "Planificado", 60],
            ["2026-11-24", "07:00", "08:00", "Gimnasio", "Salud", "Hacer ejercicio", "Realizado", 60],
            ["2026-11-24", "22:00", "23:30", "Redes sociales", "Ocio", "Ninguna", "Realizado", 90],
            ["2026-11-25", "18:00", "20:00", "Estilos CSS", "Académica", "Proyecto Front-End", "Planificado", 120],
            ["2026-11-25", "18:00", "19:00", "Estilos CSS", "Académica", "Proyecto Front-End", "Realizado", 60],
            ["2026-11-25", "21:30", "23:00", "Redes sociales", "Ocio", "Ninguna", "Realizado", 90],
            ["2026-11-26", "07:00", "08:00", "Gimnasio", "Salud", "Hacer ejercicio", "Planificado", 60],
            ["2026-11-26", "20:00", "22:00", "Series", "Ocio", "Ninguna", "Realizado", 120],
            ["2026-11-27", "18:00", "21:00", "Lógica JavaScript", "Académica", "Proyecto Front-End", "Planificado", 180],
            ["2026-11-27", "20:00", "21:00", "Cena familiar", "Familiar", "Ninguna", "Realizado", 60],
            ["2026-11-28", "10:00", "11:00", "Lectura", "Personal", "Leer 1 libro", "Planificado", 60]
        ];
        /*recorre el arreglo r es el registro y i pocision */
        return registros.map((r, i) => ({
            /*crea un id incremental y lo demas le da un nombre a cada posicion del arreglo 
            r[1] pasa a llamarse inicio*/
            id: "ejemplo-" + i, fecha: r[0], inicio: r[1], fin: r[2],
            nombre: r[3], categoria: r[4], prioridad: r[5], tipo: r[6], minutos: r[7]
        }));
    }

    function leer(clave, alternativa) {
        try {
            const texto = localStorage.getItem(clave);
            return texto === null ? alternativa : JSON.parse(texto);
        } catch {
            aviso.textContent = "No se pudieron leer los datos guardados en este navegador.";
            return alternativa;
        }
    }

    function guardar(clave, valor) {
        try {
            localStorage.setItem(clave, JSON.stringify(valor));
            return true;
        } catch {
            aviso.textContent = "No se pudo guardar. Comprueba que el navegador permita almacenamiento local.";
            return false;
        }
    }

    let actividades = leer("actividades", null);
    if (actividades === null) {
        actividades = datosEjemplo();
        guardar("actividades", actividades);
    }
    if (!Array.isArray(actividades)) actividades = [];
    let reflexiones = leer(claveReflexiones, {});
    if (!reflexiones || typeof reflexiones !== "object" || Array.isArray(reflexiones)) reflexiones = {};

    function fechaLocal(fecha) {
        return fecha.getFullYear() + "-" + String(fecha.getMonth() + 1).padStart(2, "0") + "-" + String(fecha.getDate()).padStart(2, "0");
    }

    function obtenerSemana() {
        if (!semana.value) semana.value = fechaLocal(new Date());
        const lunes = new Date(semana.value + "T00:00:00");
        lunes.setDate(lunes.getDate() - (lunes.getDay() + 6) % 7);
        const domingo = new Date(lunes);
        domingo.setDate(lunes.getDate() + 6);
        return { lunes: fechaLocal(lunes), domingo: fechaLocal(domingo) };
    }

    function tiempo(minutos) {
        const horas = Math.floor(minutos / 60);
        const resto = minutos % 60;
        if (!horas) return resto + " min";
        return horas + " h" + (resto ? " " + resto + " min" : "");
    }

    function elemento(etiqueta, clase, texto) {
        const nodo = document.createElement(etiqueta);
        nodo.className = clase;
        if (texto !== undefined) nodo.textContent = texto;
        return nodo;
    }

    function filaBarra(nombre, minutos, maximo, real) {
        const fila = elemento("div", "fila-barra");
        const pista = elemento("div", "pista");
        pista.setAttribute("aria-hidden", "true");
        const relleno = elemento("span", "relleno" + (real ? " real" : ""));
        relleno.style.width = (minutos / maximo * 100) + "%";
        pista.append(relleno);
        fila.append(elemento("span", "", nombre), pista, elemento("strong", "", minutos + " min"));
        return fila;
    }

    function actualizar() {
        const { lunes, domingo } = obtenerSemana();
        const mostrarFecha = fecha => fecha.split("-").reverse().join("/");
        document.getElementById("rango-semana").textContent = mostrarFecha(lunes) + " – " + mostrarFecha(domingo);
        const prioridades = new Map();
        actividades.forEach(actividad => {
            if (!actividad || typeof actividad.fecha !== "string" || actividad.fecha < lunes || actividad.fecha > domingo) return;
            if (typeof actividad.prioridad !== "string" || !actividad.prioridad.trim() || actividad.prioridad === "Ninguna") return;
            if (!["Planificado", "Realizado"].includes(actividad.tipo)) return;
            const minutos = Number(actividad.minutos);
            if (!Number.isFinite(minutos) || minutos < 0) return;
            if (!prioridades.has(actividad.prioridad)) prioridades.set(actividad.prioridad, { planeado: 0, real: 0 });
            prioridades.get(actividad.prioridad)[actividad.tipo === "Planificado" ? "planeado" : "real"] += minutos;
        });
        let planeado = 0;
        let real = 0;
        let maximo = 1;
        prioridades.forEach(datos => {
            planeado += datos.planeado;
            real += datos.real;
            maximo = Math.max(maximo, datos.planeado, datos.real);
        });
        document.getElementById("total-planeado").textContent = tiempo(planeado);
        document.getElementById("total-ejecutado").textContent = tiempo(real);
        const cumplimiento = document.getElementById("cumplimiento");
        cumplimiento.textContent = planeado ? Math.round(real / planeado * 100) + " %" : "—";
        cumplimiento.className = "valor " + (planeado && real >= planeado ? "completo" : "pendiente");
        const contenedor = document.getElementById("prioridades");
        contenedor.replaceChildren();
        prioridades.forEach((datos, nombre) => {
            const bloque = elemento("article", "prioridad-revision");
            const encabezado = elemento("div", "encabezado-prioridad");
            const porcentaje = datos.planeado ? Math.round(datos.real / datos.planeado * 100) + " %" : "Sin plan";
            encabezado.append(elemento("h3", "", nombre), elemento("span", "porcentaje" + (datos.planeado && datos.real >= datos.planeado ? " completo" : ""), porcentaje));
            const diferencia = datos.planeado - datos.real;
            let mensaje = "Cumpliste con el tiempo planeado.";
            if (!datos.planeado) mensaje = "Registraste " + tiempo(datos.real) + " sin tiempo planeado.";
            else if (diferencia > 0) mensaje = "Te faltaron " + tiempo(diferencia) + " respecto a lo planeado.";
            else if (diferencia < 0) mensaje = "Superaste lo planeado en " + tiempo(-diferencia) + ".";
            bloque.append(encabezado, filaBarra("Planeado", datos.planeado, maximo, false), filaBarra("Real", datos.real, maximo, true), elemento("p", "diferencia", mensaje));
            contenedor.append(bloque);
        });
        if (!prioridades.size) contenedor.append(elemento("p", "sin-datos", "No hay actividades asociadas a prioridades esta semana. Regístralas en Actividades o carga los datos de ejemplo."));
        reflexion.value = typeof reflexiones[lunes] === "string" ? reflexiones[lunes] : "";
        estado.textContent = "Se guarda automáticamente por semana.";
    }

    semana.addEventListener("change", actualizar);
    reflexion.addEventListener("input", () => {
        reflexiones[obtenerSemana().lunes] = reflexion.value;
        estado.textContent = guardar(claveReflexiones, reflexiones)
            ? "Reflexión guardada automáticamente para esta semana."
            : "No se pudo guardar la reflexión. Tu texto sigue en pantalla.";
    });
    document.getElementById("cargar-ejemplos").addEventListener("click", () => {
        if (!confirm("¿Deseas reemplazar todas las actividades por los datos de ejemplo? Tus reflexiones se conservarán.")) return;
        const ejemplos = datosEjemplo();
        if (!guardar("actividades", ejemplos)) return;
        actividades = ejemplos;
        semana.value = "2026-11-26";
        actualizar();
    });
    document.getElementById("borrar-todo").addEventListener("click", () => {
        if (!confirm("¿Deseas borrar todas las actividades y las reflexiones de todas las semanas? Esto también vaciará Actividades.")) return;
        if (!guardar("actividades", [])) return;
        actividades = [];
        if (guardar(claveReflexiones, {})) reflexiones = {};
        actualizar();
    });
    // Refleja cambios realizados desde otra pestaña de Actividades.
    window.addEventListener("storage", evento => {
        if (evento.key === "actividades" || evento.key === claveReflexiones || evento.key === null) {
            const nuevos = leer("actividades", []);
            actividades = Array.isArray(nuevos) ? nuevos : [];
            const notas = leer(claveReflexiones, {});
            reflexiones = notas && typeof notas === "object" && !Array.isArray(notas) ? notas : {};
            actualizar();
        }
    });
    actualizar();
})(); /*evitar conflictos con otros scripts*/
