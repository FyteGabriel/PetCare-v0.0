"use strict";

document.addEventListener("DOMContentLoaded", function () {
    const buscador = document.querySelector("[data-search]");
    if (buscador) {
        const filas = document.querySelectorAll("[data-record]");
        const estado = document.querySelector("[data-search-status]");
        function normalizar(texto) {
            return texto.normalize("NFD").replace(/[\u0300-\u036f]/g, "").toLowerCase();
        }
        function filtrar() {
            const texto = normalizar(buscador.value);
            let visibles = 0;
            for (const fila of filas) {
                fila.hidden = !normalizar(fila.textContent).includes(texto);
                if (!fila.hidden) visibles++;
            }
            estado.textContent = filas.length ? `${visibles} de ${filas.length} registros` : "Sin registros";
        }
        buscador.addEventListener("input", filtrar);
        filtrar();
    }

    for (const formulario of document.querySelectorAll("form")) {
        for (const selector of formulario.querySelectorAll("select[required]")) {
            if (Array.from(selector.options).some(opcion => opcion.value && !opcion.disabled)) continue;
            const aviso = document.createElement("p");
            aviso.className = "alert alert-secondary";
            aviso.textContent = "Registra primero las opciones activas necesarias en los módulos correspondientes.";
            formulario.prepend(aviso);
            for (const boton of formulario.querySelectorAll('button[type="submit"]')) {
                boton.disabled = true;
            }
            break;
        }
    }

    const contacto = document.querySelector("[data-contact-demo]");
    if (contacto) {
        contacto.addEventListener("submit", function (evento) {
            evento.preventDefault();
            document.querySelector("[data-contact-status]").textContent =
                "Formulario de demostración. El mensaje no fue enviado.";
        });
    }
});
