<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Dashboard">
    <div id="estadisticas" data-url="${base}/dashboard?tablas=true">
        <jsp:include page="componentes/estadisticas.jsp"/>
    </div>
    <p class="small text-secondary" id="estado" role="status">Actualización automática cada 5 segundos.</p>
    <script src="${base}/js/dashboard.js" defer></script>
</pet:pagina>
