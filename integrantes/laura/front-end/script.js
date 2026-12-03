
const formulario = document.querySelector("#formularioPrioridad, #formPrioridad");
const campoNombre = document.querySelector("#nombrePrioridad") || formulario.querySelector('input[type="text"]');
const campoMinutos = document.querySelector("#minutosPrioridad") || formulario.querySelector('input[type="number"]');
const campoProposito = document.querySelector("#proposito") || document.querySelector(".tarjeta textarea");
const lista = document.querySelector(".lista-prioridades");
const contador = document.querySelector("#contador, .contador");
const mensaje = document.querySelector("#mensaje, .mensaje");
const avisoListaVacia = document.querySelector("#listaVacia, .listaComentario");

//recupera la información guardada si aún no hay se usa una lista vacía
let prioridades = JSON.parse(localStorage.getItem("prioridades")) || [];

//muestra en la pantalla las prioridades guardadas
function mostrarPrioridades() {
    lista.innerHTML = "";

    prioridades.forEach(function (prioridad, indice) {
        const fila = document.createElement("li");
        fila.className = "fila-prioridad";
        const nombre = document.createElement("strong");
        const minutos = document.createElement("span");
        const botonEliminar = document.createElement("button");

        nombre.textContent = prioridad.nombre;
        minutos.textContent = " ⏱️ " + prioridad.minutos + " minutos";


        botonEliminar.type = "button";
        botonEliminar.textContent = "Eliminar";
        botonEliminar.addEventListener("click", function () {
            prioridades.splice(indice, 1);
            guardarYMostrar();
        });

        fila.append(nombre, minutos,  botonEliminar);
        lista.append(fila);
    });

    contador.textContent = prioridades.length + "/4";
    avisoListaVacia.hidden = prioridades.length > 0;
}

//guardam la lista 
function guardarYMostrar() {
    localStorage.setItem("prioridades", JSON.stringify(prioridades));
    mostrarPrioridades();
}

//al enviar el formulario le agregamos una prioridad nueva
formulario.addEventListener("submit", function (evento) {
    evento.preventDefault();

    const nombre = campoNombre.value.trim();
    const minutos = Number(campoMinutos.value);

    if (nombre === "" || minutos < 1) {
        mensaje.textContent = "Escribe una prioridad y sus minutos.";
    } else if (prioridades.length >= 4) {
        mensaje.textContent = "Solo puedes agregar 4 prioridades.";
    } else {
        prioridades.push({ nombre: nombre, minutos: minutos, activa: true });
        guardarYMostrar();
        formulario.reset();
        mensaje.textContent = "";
    }
});

//guardamos el proposito cada vez que se escribe
campoProposito.value = localStorage.getItem("proposito") || "";
campoProposito.addEventListener("input", function () {
    localStorage.setItem("proposito", campoProposito.value);
});


mostrarPrioridades();