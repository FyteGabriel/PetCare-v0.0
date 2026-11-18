<%@ tag pageEncoding="UTF-8" body-content="empty" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="ruta" required="true" %>
<%@ attribute name="id" required="true" type="java.lang.Object" %>
<%@ attribute name="texto" required="true" %>
<%@ attribute name="confirmacion" required="true" %>

<form class="d-inline" action="<c:url value="${ruta}"/>" method="post"
      data-confirmacion="<c:out value="${confirmacion}"/>" onsubmit="return confirm(this.dataset.confirmacion)">
    <input type="hidden" name="id" value="<c:out value="${id}"/>">
    <button class="btn btn-sm btn-outline-danger" type="submit"><c:out value="${texto}"/></button>
</form>
