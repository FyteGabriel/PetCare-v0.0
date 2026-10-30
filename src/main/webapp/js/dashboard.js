"use strict";

document.addEventListener("DOMContentLoaded", () => {
    const filas = Array.from(document.querySelectorAll("#dashboard-series [data-dia]"));
    if (!filas.length || typeof Chart === "undefined") return;

    const fechas = filas.map(fila => fila.dataset.dia.slice(5).split("-").reverse().join("/"));
    const valores = campo => filas.map(fila => Number(fila.dataset[campo]));
    const soles = new Intl.NumberFormat("es-PE", { style: "currency", currency: "PEN" });
    const entero = new Intl.NumberFormat("es-PE", { maximumFractionDigits: 0 });

    const anotaciones = {
        id: "anotaciones",
        afterDatasetsDraw(chart) {
            const datos = chart.data.datasets[0].data;
            const contexto = chart.ctx;
            if (!datos.some(valor => valor > 0)) {
                const area = chart.chartArea;
                contexto.save(); contexto.fillStyle = "#798475"; contexto.font = "13px Arial";
                contexto.textAlign = "center";
                contexto.fillText("Sin movimientos en este periodo", (area.left + area.right) / 2, (area.top + area.bottom) / 2);
                contexto.restore();
            } else if (chart.config.type === "bar" && datos.length <= 14) {
                contexto.save(); contexto.fillStyle = "#405a4b"; contexto.font = "12px Arial"; contexto.textAlign = "center";
                chart.getDatasetMeta(0).data.forEach((barra, i) => {
                    if (datos[i] > 0) contexto.fillText(entero.format(datos[i]), barra.x, barra.y - 7);
                });
                contexto.restore();
            }
        }
    };

    function dibujar(id, campo, titulo, tipo, color, moneda = false) {
        const datos = valores(campo);
        const canvas = document.getElementById(id);
        if (!canvas) return;
        new Chart(canvas, {
            type: tipo,
            plugins: [anotaciones],
            data: {
                labels: fechas,
                datasets: [{
                    label: titulo, data: datos, borderColor: color,
                    backgroundColor: tipo === "line" ? "#356b6110" : color,
                    fill: tipo === "line", borderWidth: tipo === "line" ? 2 : 0,
                    pointRadius: datos.length <= 14 ? 3 : 2, pointHoverRadius: 5,
                    tension: 0, borderRadius: 2, maxBarThickness: 28
                }]
            },
            options: {
                responsive: true, maintainAspectRatio: false, animation: false,
                layout: { padding: { top: 18, right: 8 } },
                interaction: { mode: "index", intersect: false },
                plugins: {
                    legend: { display: false },
                    tooltip: {
                        displayColors: false, backgroundColor: "#294239", padding: 10,
                        callbacks: { label: item => `${titulo}: ${moneda ? soles.format(item.raw) : entero.format(item.raw)}` }
                    }
                },
                scales: {
                    x: { grid: { display: false }, border: { display: false }, ticks: { color: "#748071", font: { family: "Arial", size: 11 }, maxTicksLimit: 7, maxRotation: 0 } },
                    y: {
                        beginAtZero: true, suggestedMax: Math.max(...datos, moneda ? 100 : 3) * 1.2,
                        border: { display: false }, grid: { color: "#e9ede6" },
                        ticks: { precision: 0, maxTicksLimit: 5, color: "#748071", font: { family: "Arial", size: 11 }, callback: valor => moneda ? `S/ ${entero.format(valor)}` : entero.format(valor) }
                    }
                }
            }
        });
    }

    dibujar("citas-registradas", "registradas", "Citas creadas", "line", "#356b61");
    dibujar("citas-atendidas", "atendidas", "Atenciones", "bar", "#77967b");
    dibujar("citas-canceladas", "canceladas", "Cancelaciones", "bar", "#b28c75");
    dibujar("ingresos-diarios", "ingresos", "Ingresos estimados", "line", "#4f747d", true);
    dibujar("clientes-nuevos", "clientes", "Clientes nuevos", "bar", "#8e9e74");
});
