// buscamos en el HTML el formulario, el campo y los espacios del resultado
// querySelector usa # porque estos elementos tienen un id
const formulario = document.querySelector("#formularioTiempo");
const campoMinutos = document.querySelector("#minutos");
const titulo = document.querySelector("#tituloResultado");
const descripcion = document.querySelector("#descripcionResultado");
const opciones = document.querySelector("#opciones");

// mostramos ideas que quepan dentro del tiempo que escribió el estudiante
formulario.addEventListener("submit", function (evento) {
    // evitamos que la página se recargue al enviar el formulario
    evento.preventDefault();
    // el valor del campo llega como texto, por eso lo convertimos a número
    const minutos = Number(campoMinutos.value);
    // comprobamos que sea un número entero dentro del tiempo permitido
    if (!Number.isInteger(minutos) || minutos < 5 || minutos > 600) {
        descripcion.textContent = "Escribe un número entero entre 5 y 600 minutos.";
        // quitamos las recomendaciones anteriores y terminamos aquí
        opciones.innerHTML = "";
        return;
    }

    // guardamos dos ideas según el tiempo disponible
    let ideas;
    if (minutos < 30) {
        // con menos de 30 minutos proponemos un repaso corto
        ideas = ["Repaso activo: dedica " + minutos + " minutos a responder preguntas sin mirar tus apuntes.", "Tarjetas: usa el tiempo para recordar conceptos y revisar los que olvidaste."];
    } else if (minutos < 60) {
        // aquí ya cabe un bloque de 25 minutos y un descanso de 5
        ideas = ["Pomodoro: estudia 25 minutos y descansa 5. Usa los minutos restantes para repasar o preparar la siguiente sesión.", "Explícalo con tus palabras: estudia un tema y después intenta enseñarlo sin mirar tus apuntes."];
    } else {
        // cada ciclo dura 30 minutos; floor deja solo los ciclos completos
        const ciclos = Math.floor(minutos / 30);
        // el símbolo % nos dice cuántos minutos sobran después de esos ciclos
        const restantes = minutos % 30;
        ideas = ["Pomodoro: puedes hacer " + ciclos + " bloques de 25 minutos de estudio y 5 de descanso. Te quedan " + restantes + " minutos para organizarte o repasar.", "Práctica y repaso: divide el tiempo entre resolver ejercicios, revisar errores y descansar."];
    }
    // actualizamos el texto y limpiamos las ideas que se mostraron antes
    titulo.textContent = "Tienes " + minutos + " minutos";
    descripcion.textContent = "Elige una de estas ideas y adáptala a tu materia:";
    opciones.innerHTML = "";
    // recorremos la lista y creamos un párrafo para cada idea
    ideas.forEach(function (idea) {
        const opcion = document.createElement("p");
        // esta clase permite darle estilo a la recomendación desde el CSS
        opcion.className = "opcion";
        opcion.textContent = idea;
        opciones.append(opcion);
    });
});

// cambiamos el consejo cuando el estudiante quiera otra idea
const consejos = [
    "Antes de empezar, deja el celular lejos y define una sola meta para tu sesión.",
    "Al terminar, anota qué aprendiste y qué necesitas repasar después.",
    "Haz una pausa corta entre bloques y vuelve con una tarea concreta.",
    "Prueba recordar el tema antes de volver a leer tus apuntes."
];
// empezamos con el primer consejo, que ocupa la posición 0 de la lista
let consejoActual = 0;
document.querySelector("#otroConsejo").addEventListener("click", function () {
    // avanzamos una posición; % hace que volvamos a 0 al terminar la lista
    consejoActual = (consejoActual + 1) % consejos.length;
    // cambiamos el texto que se ve en la página
    document.querySelector("#consejoTexto").textContent = consejos[consejoActual];
});
