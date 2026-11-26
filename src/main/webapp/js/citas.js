// Al regresar de otra pestaña, conservar solo las selecciones aún disponibles.
async function actualizarAgenda() {
    const panel = document.getElementById("horarios");
    try {
        const respuesta = await fetch(panel.dataset.url, { cache: "no-store" });
        if (respuesta.redirected) {
            location.assign(respuesta.url);
            return;
        }
        if (!respuesta.ok) return;
        const pagina = new DOMParser().parseFromString(await respuesta.text(), "text/html");
        const turno = panel.querySelector(":checked")?.value;
        panel.replaceChildren(...pagina.getElementById("horarios").childNodes);
        for (const radio of panel.querySelectorAll("input")) radio.checked = radio.value === turno;
        for (const id of ["mascotaId", "servicioId"]) {
            const lista = document.getElementById(id);
            const elegido = lista.value;
            lista.replaceChildren(...pagina.getElementById(id).options);
            lista.value = elegido;
            if (lista.selectedIndex < 0) lista.selectedIndex = 0;
        }
        document.querySelector("#reserva button").disabled = !panel.querySelector("input");
    } catch {
        // El botón Ver horarios permite volver a consultar si falla la conexión.
    }
}

document.addEventListener("visibilitychange", () => {
    if (!document.hidden) actualizarAgenda();
});
window.addEventListener("pageshow", evento => {
    if (evento.persisted) actualizarAgenda();
});
