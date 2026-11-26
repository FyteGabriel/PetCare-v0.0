<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Contacto">
    <div class="row g-4">
        <div class="col-lg-4">
            <form onsubmit="event.preventDefault(); document.getElementById('aviso').hidden = false;">
                <h2 class="h5">Consulta de demostración</h2>
                <label for="nombre">Nombre</label>
                <input class="form-control mb-3" id="nombre" required>
                <label for="correo">Correo</label>
                <input class="form-control mb-3" id="correo" type="email" required>
                <label for="telefono">Teléfono</label>
                <input class="form-control mb-3" id="telefono" type="tel" required>
                <label for="mensaje">Mensaje</label>
                <textarea class="form-control mb-3" id="mensaje" rows="3" required></textarea>
                <button class="btn btn-primary" type="submit">Probar consulta</button>
                <p id="aviso" class="form-text mb-0" role="status" hidden>Demostración. El mensaje no se envió.</p>
            </form>
        </div>
        <div class="col-lg-8">
            <section class="mb-4">
                <h2 class="h5">Consultorio veterinario</h2>
                <p class="mb-1">Ubicación: Huancayo, Perú.</p>
                <p class="mb-1">Teléfono: 999 999 999</p>
                <p class="mb-0">Horario de atención: lunes a domingo, de 08:00 a 18:00.</p>
            </section>
        </div>
    </div>
</pet:pagina>
