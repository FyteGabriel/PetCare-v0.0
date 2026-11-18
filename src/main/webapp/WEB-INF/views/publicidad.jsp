<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Publicidad"/>
<%@ include file="componentes/inicio.jspf" %>

<img class="img-fluid mb-3" src="${base}/images/publicidad.png"
     width="480" alt="Cuidado y atención veterinaria PetCare">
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

<%@ include file="componentes/footer.jspf" %>
