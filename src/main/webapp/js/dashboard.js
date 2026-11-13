const dias = Array.from(document.querySelectorAll("#dashboard-series tr"));
const etiquetas = dias.map(fila => fila.cells[0].textContent.trim().slice(5).split("-").reverse().join("/"));
const formato = new Intl.NumberFormat("es-PE", {maximumFractionDigits: 2});

for (const canvas of document.querySelectorAll("canvas[data-columna]")) {
    const valores = dias.map(fila => Number(fila.cells[Number(canvas.dataset.columna)].textContent));
    dibujarLinea(canvas, valores);
}

function dibujarLinea(canvas, valores) {
    const contexto = canvas.getContext("2d");
    const izquierda = 64;
    const derecha = canvas.width - 32;
    const arriba = 28;
    const abajo = canvas.height - 36;
    const paso = Math.max(1, Math.ceil(Math.max(...valores) / 4));
    const maximo = paso * 4;
    const x = i => izquierda + i * (derecha - izquierda) / (valores.length - 1);
    const y = valor => abajo - (abajo - arriba) * valor / maximo;

    contexto.font = "16px system-ui";
    contexto.fillStyle = "#495057";
    contexto.strokeStyle = "#dee2e6";
    contexto.textAlign = "right";

    for (let valor = 0; valor <= maximo; valor += paso) {
        contexto.fillText(formato.format(valor), izquierda - 8, y(valor) + 5);
        contexto.beginPath();
        contexto.moveTo(izquierda, y(valor));
        contexto.lineTo(derecha, y(valor));
        contexto.stroke();
    }

    contexto.textAlign = "center";
    etiquetas.forEach((fecha, i) => contexto.fillText(fecha, x(i), abajo + 25));
    contexto.strokeStyle = "#0d6efd";
    contexto.lineWidth = 3;
    contexto.beginPath();
    valores.forEach((valor, i) => {
        if (i === 0) contexto.moveTo(x(i), y(valor));
        else contexto.lineTo(x(i), y(valor));
    });
    contexto.stroke();

    contexto.fillStyle = "#084298";
    valores.forEach((valor, i) => {
        contexto.beginPath();
        contexto.arc(x(i), y(valor), 4, 0, 2 * Math.PI);
        contexto.fill();
        contexto.fillText(formato.format(valor), x(i), y(valor) - 11);
    });
}
