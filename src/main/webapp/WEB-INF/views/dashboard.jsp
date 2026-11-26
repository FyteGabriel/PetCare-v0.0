<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Dashboard"/>
<%@ include file="componentes/inicio.jspf" %>

<div id="estadisticas" data-url="${base}/dashboard?tablas=true">
    <jsp:include page="componentes/estadisticas.jsp"/>
</div>
<p class="small text-secondary" id="estado" role="status">Actualización automática cada 5 segundos.</p>
<script src="${base}/js/dashboard.js" defer></script>

<%@ include file="componentes/footer.jspf" %>
