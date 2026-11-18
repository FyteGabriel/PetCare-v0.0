<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Publicidad"/>
<%@ include file="componentes/inicio.jspf" %>

<img class="img-fluid rounded mb-3 w-auto" src="${base}/images/publicidad.png"
     width="480" alt="Cuidado y atención veterinaria PetCare">
<h2 class="h5">Servicios de la veterinaria</h2>
<ul class="list-group mb-3">
    <li class="list-group-item">Consulta general</li>
    <li class="list-group-item">Vacunación</li>
    <li class="list-group-item">Desparasitación</li>
    <li class="list-group-item">Cirugía menor</li>
    <li class="list-group-item">Control preventivo</li>
</ul>
<a class="btn btn-primary" href="${base}/login">Ingresar</a>
<a class="btn btn-outline-secondary" href="${base}/contacto">Ver contacto</a>

<%@ include file="componentes/footer.jspf" %>
