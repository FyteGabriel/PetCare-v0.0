<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Publicidad">
    <img class="d-block w-100 h-auto mb-3" src="${base}/images/publicidad.png"
         alt="Cuidado y atención veterinaria PetCare">
    <section class="px-3">
        <h2 class="h5">Servicios de la veterinaria</h2>
        <ul>
            <li>Consulta general</li>
            <li>Vacunación</li>
            <li>Desparasitación</li>
            <li>Cirugía menor</li>
            <li>Control preventivo</li>
        </ul>
        <a class="btn btn-primary" href="${base}/login">Ingresar</a>
        <a class="btn btn-outline-secondary" href="${base}/contacto">Ver contacto</a>
    </section>
</pet:pagina>
