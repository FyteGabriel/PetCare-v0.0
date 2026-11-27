<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Dashboard"/><%@ include file="componentes/cabecera.jspf" %>
<div id="estadisticas"><jsp:include page="componentes/estadisticas.jsp"/></div>
<script>
    async function recargar() {
        if (document.hidden) return;
        const r = await fetch("${base}/dashboard?tablas=true", { cache: "no-store" });
        if (r.ok) document.getElementById("estadisticas").innerHTML = await r.text();
    }
    setInterval(recargar, 3000);
    document.addEventListener("visibilitychange", recargar);
</script>
<%@ include file="componentes/pie.jspf" %>
