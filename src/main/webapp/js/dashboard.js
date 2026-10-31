"use strict";

document.addEventListener("DOMContentLoaded", function () {
    if (typeof Chart === "undefined") return;

    const filas = Array.from(document.querySelectorAll("#dashboard-series tr"));
    const fechas = filas.map(fila => fila.dataset.dia);

    for (const canvas of document.querySelectorAll("canvas[data-campo]")) {
        const valores = filas.map(fila => Number(fila.dataset[canvas.dataset.campo]));

        new Chart(canvas, {
            type: "line",
            data: {
                labels: fechas,
                datasets: [{
                    label: canvas.getAttribute("aria-label"),
                    data: valores,
                    backgroundColor: "#356b61",
                    borderColor: "#356b61",
                    borderWidth: 1,
                    pointRadius: 4
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                animation: false,
                plugins: { legend: { display: false } },
                scales: { y: { beginAtZero: true, ticks: { precision: 0 } } }
            }
        });
    }
});
