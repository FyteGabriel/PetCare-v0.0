const tablas = document.getElementById("estadisticas");
const estado = document.getElementById("estado");

async function actualizar() {
    try {
        if (document.hidden) return;
        const respuesta = await fetch(tablas.dataset.url, { cache: "no-store" });
        if (respuesta.redirected) {
            location.assign(respuesta.url);
            return;
        }
        if (!respuesta.ok) throw new Error();
        tablas.innerHTML = await respuesta.text();
        estado.textContent = "Actualizado a las " + new Date().toLocaleTimeString("es-PE");
    } catch {
        estado.textContent = "No se pudo actualizar. Se conservan los últimos datos.";
    } finally {
        setTimeout(actualizar, 5000);
    }
}
setTimeout(actualizar, 5000);
