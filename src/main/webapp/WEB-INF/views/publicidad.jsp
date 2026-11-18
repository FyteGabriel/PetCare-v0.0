<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Publicidad">
    <img class="img-fluid rounded mb-3 w-auto" src="${pageContext.request.contextPath}/images/publicidad.png"
         width="480" alt="Cuidado y atención veterinaria PetCare">
    <h2 class="h5">Servicios de la veterinaria</h2>
    <ul class="list-group mb-3">
        <li class="list-group-item">Consulta general</li>
        <li class="list-group-item">Vacunación</li>
        <li class="list-group-item">Desparasitación</li>
        <li class="list-group-item">Cirugía menor</li>
        <li class="list-group-item">Control preventivo</li>
    </ul>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/login">Ingresar</a>
    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/contacto">Ver contacto</a>
</pet:pagina>
