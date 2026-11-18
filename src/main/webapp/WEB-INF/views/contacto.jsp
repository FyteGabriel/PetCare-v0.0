<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Contacto"/>
<%@ include file="componentes/inicio.jspf" %>

<section class="bg-white border rounded p-3 mb-4">
    <h2 class="h5">Consultorio veterinario</h2>
    <p class="mb-1">Ubicación: Huancayo, Perú.</p>
    <p class="mb-1">Teléfono: 999 999 999</p>
    <p class="mb-0">Horario de atención: lunes a domingo, de 08:00 a 18:00.</p>
</section>
<form class="bg-white border rounded p-3"
      onsubmit="event.preventDefault(); document.getElementById('aviso').hidden = false;">
    <h2 class="h5">Consulta de demostración</h2>
    <div class="row g-3 mb-3">
        <div class="col-md-4">
            <label class="form-label" for="nombre">Nombre</label>
            <input class="form-control" id="nombre" required>
        </div>
        <div class="col-md-4">
            <label class="form-label" for="correo">Correo</label>
            <input class="form-control" id="correo" type="email" required>
        </div>
        <div class="col-md-4">
            <label class="form-label" for="telefono">Teléfono</label>
            <input class="form-control" id="telefono" type="tel" required>
        </div>
        <div class="col-12">
            <label class="form-label" for="mensaje">Mensaje</label>
            <textarea class="form-control" id="mensaje" rows="3" required></textarea>
        </div>
    </div>
    <button class="btn btn-primary" type="submit">Probar consulta</button>
    <p id="aviso" class="form-text mb-0" role="status" hidden>Demostración. El mensaje no se envió.</p>
</form>

<%@ include file="componentes/footer.jspf" %>
