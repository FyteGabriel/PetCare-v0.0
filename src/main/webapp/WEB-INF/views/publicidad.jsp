<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Publicidad"/>
<%@ include file="componentes/inicio.jspf" %>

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
<%@ include file="componentes/footer.jspf" %>
