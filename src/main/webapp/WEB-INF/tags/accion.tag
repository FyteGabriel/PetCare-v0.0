<%@ tag pageEncoding="UTF-8" body-content="scriptless" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="ruta" required="true" %>
<%@ attribute name="id" required="true" %>
<%@ attribute name="texto" required="true" %>
<form class="d-inline" action="${ruta}" method="post" onsubmit="return confirm('¿${texto} este registro?')">
    <button class="btn btn-sm btn-outline-secondary" name="id" value="${id}">${texto}</button>
</form>
