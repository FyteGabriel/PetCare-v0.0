<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Publicidad"/><%@ include file="componentes/cabecera.jspf" %>
<img src="${base}/images/publicidad.png" alt="PetCare" style="max-width:100%">
<h5>Servicios de la veterinaria</h5>
<ul>
    <li>Consulta general</li>
    <li>Vacunación</li>
    <li>Desparasitación</li>
    <li>Cirugía menor</li>
    <li>Control preventivo</li>
</ul>
<a href="${base}/login">Ingresar</a> | <a href="${base}/contacto">Ver contacto</a>
<%@ include file="componentes/pie.jspf" %>
