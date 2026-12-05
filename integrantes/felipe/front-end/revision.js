"use strict"; /*Ayuda a detectar errores comunes*/

(() => {

    /*busca un elemento por el id() en el html y lo guarda en la constante del ismo nombre*/
    const semana = document.getElementById("semana");
    const reflexion = document.getElementById("reflexion");
    const estado = document.getElementById("estado-guardado");
    /*localStorage es un espacio en el navegador que guarda los elementos asi cierre la pagina*/
    /*estas claves guardan solamente los datos de esta pestaña de revision*/
    const claveRegistros = "revisionRegistros";
    const claveReflexiones = "revisionReflexiones";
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
    /*Lee un dato de localStorage y devuelve el valor alternativo si no existe o si ocurre un error*/
    function leer(clave, alternativa) {
        try {
            const dato = localStorage.getItem(clave);
            return dato === null ? alternativa : JSON.parse(dato);
        } catch {
            return alternativa;
        }
    }

    /*convierte el arreglo o el objeto en texto para poder guardarlo en el navegador*/
    function guardar(clave, valor) {
        try {
            localStorage.setItem(clave, JSON.stringify(valor));
            return true;
        } catch {
            estado.textContent = "No se pudo guardar. Revisa si el navegador permite almacenamiento local.";
            return false;
        }
    }

    /*carga los datos propios de revision y usa los ejemplos la primera vez*/
    let registrosRevision = leer(claveRegistros, null);

    if (!Array.isArray(registrosRevision)) {
        registrosRevision = datosEjemplo();
        guardar(claveRegistros, registrosRevision);
    }

    /*las reflexiones se guardan en un objeto usando el lunes de cada semana como clave*/
    let reflexiones = leer(claveReflexiones, {});

    if (!reflexiones || typeof reflexiones !== "object" || Array.isArray(reflexiones)) {
        reflexiones = {};
    }

    /*organiza la fecha como año-mes-dia para compararla con las fechas del arreglo*/
    function fechaLocal(fecha) {
        const anio = fecha.getFullYear();
        const mes = String(fecha.getMonth() + 1).padStart(2, "0");
        const dia = String(fecha.getDate()).padStart(2, "0");

        return anio + "-" + mes + "-" + dia;
    }

    /*busca el lunes y el domingo de la fecha seleccionada en el calendario*/
    function obtenerSemana() {
        if (!semana.value) {
            semana.value = fechaLocal(new Date());
        }

        const lunes = new Date(semana.value + "T00:00:00");
        const diferencia = (lunes.getDay() + 6) % 7;
        lunes.setDate(lunes.getDate() - diferencia);

        const domingo = new Date(lunes);
        domingo.setDate(lunes.getDate() + 6);

        return {
            lunes: fechaLocal(lunes),
            domingo: fechaLocal(domingo)
        };
    }

    /*convierte los minutos en horas y minutos para mostrarlos en las tarjetas*/
    function tiempo(minutos) {
        const horas = Math.floor(minutos / 60);
        const resto = minutos % 60;

        if (horas === 0) {
            return resto + " min";
        }

        return horas + " h" + (resto > 0 ? " " + resto + " min" : "");
    }

    /*crea una etiqueta html y le asigna su clase y su texto*/
    function elemento(etiqueta, clase, texto) {
        const nodo = document.createElement(etiqueta);
        nodo.className = clase;

        if (texto !== undefined) {
            nodo.textContent = texto;
        }

        return nodo;
    }

    /*crea una fila con el nombre, la barra de color y los minutos*/
    function filaBarra(nombre, minutos, maximo, real) {
        const fila = elemento("div", "fila-barra");
        const pista = elemento("div", "pista");
        const relleno = elemento("span", "relleno" + (real ? " real" : ""));

        /*calcula el ancho de cada barra usando el mayor tiempo como referencia*/
        relleno.style.width = (minutos / maximo * 100) + "%";
        pista.setAttribute("aria-hidden", "true");
        pista.appendChild(relleno);

        fila.append(
            elemento("span", "", nombre),
            pista,
            elemento("strong", "", minutos + " min")
        );

        return fila;
    }

    /*actualiza las tarjetas, las barras y la reflexion de la semana seleccionada*/
    function actualizar() {
        const { lunes, domingo } = obtenerSemana();
        const mostrarFecha = fecha => fecha.split("-").reverse().join("/");
        document.getElementById("rango-semana").textContent = mostrarFecha(lunes) + " – " + mostrarFecha(domingo);
        /*agrupa los registros por prioridad y suma sus minutos*/
        const prioridades = new Map();
        registrosRevision.forEach(actividad => {
            if (!actividad || typeof actividad.fecha !== "string" || actividad.fecha < lunes || actividad.fecha > domingo) return;
            if (typeof actividad.prioridad !== "string" || !actividad.prioridad.trim() || actividad.prioridad === "Ninguna") return;
            if (!["Planificado", "Realizado"].includes(actividad.tipo)) return;
            const minutos = Number(actividad.minutos);
            if (!Number.isFinite(minutos) || minutos < 0) return;
            if (!prioridades.has(actividad.prioridad)) prioridades.set(actividad.prioridad, { planeado: 0, real: 0 });
            prioridades.get(actividad.prioridad)[actividad.tipo === "Planificado" ? "planeado" : "real"] += minutos;
        });
        /*suma los tiempos de las prioridades para calcular los totales*/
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
        /*limpia las barras anteriores para no repetirlas al cambiar de semana*/
        const contenedor = document.getElementById("prioridades");
        contenedor.replaceChildren();
        prioridades.forEach((datos, nombre) => {
            const bloque = elemento("article", "prioridad-revision");
            const encabezado = elemento("div", "encabezado-prioridad");
            const porcentaje = datos.planeado ? Math.round(datos.real / datos.planeado * 100) + " %" : "Sin plan";
            encabezado.append(elemento("h3", "", nombre), elemento("span", "porcentaje" + (datos.planeado && datos.real >= datos.planeado ? " completo" : ""), porcentaje));
            /*compara los minutos planeados con los reales y muestra el resultado*/
            const diferencia = datos.planeado - datos.real;
            let mensaje = "Cumpliste con el tiempo planeado.";
            if (!datos.planeado) mensaje = "Registraste " + tiempo(datos.real) + " sin tiempo planeado.";
            else if (diferencia > 0) mensaje = "Te faltaron " + tiempo(diferencia) + " respecto a lo planeado.";
            else if (diferencia < 0) mensaje = "Superaste lo planeado en " + tiempo(-diferencia) + ".";
            bloque.append(encabezado, filaBarra("Planeado", datos.planeado, maximo, false), filaBarra("Real", datos.real, maximo, true), elemento("p", "diferencia", mensaje));
            contenedor.append(bloque);
        });
        if (!prioridades.size) {
            contenedor.append(elemento("p", "sin-datos", "No hay datos de revisión para esta semana. Puedes cargar los datos de ejemplo."));
        }

        /*recupera la reflexion guardada para esta semana o deja el campo vacio*/
        reflexion.value = typeof reflexiones[lunes] === "string" ? reflexiones[lunes] : "";
        estado.textContent = "Se guarda automáticamente por semana.";
    }

    /*cuando cambia la fecha vuelve a calcular toda la revision*/
    semana.addEventListener("change", actualizar);

    /*guarda la reflexion cada vez que se escribe en el cuadro de texto*/
    reflexion.addEventListener("input", () => {
        reflexiones[obtenerSemana().lunes] = reflexion.value;
        estado.textContent = guardar(claveReflexiones, reflexiones)
            ? "Reflexión guardada automáticamente para esta semana."
            : "No se pudo guardar la reflexión. Tu texto sigue en pantalla.";
    });
    /*carga los ejemplos solo en revision y conserva las reflexiones*/
    document.getElementById("cargar-ejemplos").addEventListener("click", () => {
        if (!confirm("¿Deseas reemplazar los datos de revisión por los ejemplos? Tus reflexiones se conservarán.")) return;
        const ejemplos = datosEjemplo();
        if (!guardar(claveRegistros, ejemplos)) return;
        registrosRevision = ejemplos;
        semana.value = "2026-11-26";
        actualizar();
    });
    /*borra unicamente los datos y las reflexiones guardadas en revision*/
    document.getElementById("borrar-todo").addEventListener("click", () => {
        if (!confirm("¿Deseas borrar todos los datos y las reflexiones de revisión de todas las semanas?")) return;
        if (!guardar(claveRegistros, [])) return;
        registrosRevision = [];
        if (guardar(claveReflexiones, {})) reflexiones = {};
        actualizar();
    });
    /*muestra los datos al abrir la pestaña sin depender de otros archivos js*/
    actualizar();
})(); /*evitar conflictos con otros scripts*/