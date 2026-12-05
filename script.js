// aquí guardo los minutos de cada actividad, en el mismo orden que salen en la tabla
// (redes sociales, series, maquetar HTML, estilos CSS, gimnasio, cena familiar)
var minutos = [270, 120, 90, 60, 60, 60];


// esta función se ejecuta cuando cambias el menú "Decisión" de una fila
// el campo "Nueva meta" solo se puede usar si elegiste "reducir"
function activarMeta(numero) {
  // busco el menú y el campo de esa fila usando el número
  var decision = document.getElementById("decision" + numero).value;
  var meta = document.getElementById("meta" + numero);

  if (decision == "reducir") {
    // si eligió reducir, dejo escribir en el campo
    meta.disabled = false;
  } else {
    // si eligió otra cosa, lo bloqueo y borro lo que hubiera escrito
    meta.disabled = true;
    meta.value = "";
  }
}


// esta función se ejecuta al apretar "Guardar"
// recorre las 6 filas y va contando cuántas decisiones hay de cada tipo
function calcular() {
  // empiezo con todos los contadores en cero
  var mantener = 0;
  var reducir = 0;
  var eliminar = 0;
  var recuperado = 0;

  // este for repite lo mismo 6 veces, una por cada fila (i va de 1 a 6)
  for (var i = 1; i <= 6; i++) {
    var decision = document.getElementById("decision" + i).value;
    var meta = document.getElementById("meta" + i).value;
    // como el array empieza en 0 y las filas en 1, hay que restarle uno
    var min = minutos[i - 1];

    if (decision == "mantener") {
      mantener = mantener + 1;
    }

    if (decision == "eliminar") {
      eliminar = eliminar + 1;
      // si la elimino, recupero todos sus minutos
      recuperado = recuperado + min;
    }

    if (decision == "reducir") {
      reducir = reducir + 1;
      // si la reduzco, solo recupero la diferencia entre lo que era y la nueva meta
      // (reviso que haya escrito algo y que la meta sea menor a los minutos actuales)
      if (meta != "" && Number(meta) < min) {
        recuperado = recuperado + (min - Number(meta));
      }
    }
  }

  // al final escribo los resultados en la página
  document.getElementById("nMantener").innerHTML = mantener;
  document.getElementById("nReducir").innerHTML = reducir;
  document.getElementById("nEliminar").innerHTML = eliminar;
  document.getElementById("recuperado").innerHTML = recuperado + " min";
}


// esta función se ejecuta al apretar "Borrar todo"
// deja todas las filas como "Sin decidir" y vuelve el resumen a cero
function borrarDecisiones() {
  for (var i = 1; i <= 6; i++) {
    document.getElementById("decision" + i).value = "";
    // llamo a activarMeta para que bloquee de nuevo el campo de la meta
    activarMeta(i);
  }
  calcular();
}