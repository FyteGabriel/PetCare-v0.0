<%@ tag pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="ruta" required="true" %>
<%@ attribute name="nuevo" required="true" %>
<%@ attribute name="registro" required="true" type="java.lang.Object" %>
<%@ attribute name="etiquetaNombre" %>

<c:set var="editando" value="${not empty registro}"/>
<c:set var="operacion" value="${editando ? 'actualizar' : 'guardar'}"/>
<details class="mb-3" ${editando ? 'open' : ''}>
    <summary class="btn btn-primary"><c:out value="${editando ? 'Editar registro' : nuevo}"/></summary>
    <form class="card card-body mt-2" action="<c:url value="${ruta}/${operacion}"/>" method="post">
        <c:if test="${editando}">
            <input type="hidden" name="id" value="${registro.id}">
        </c:if>
        <label class="form-label" for="nombre"><c:out value="${etiquetaNombre}" default="Nombre"/></label>
        <input class="form-control mb-3" id="nombre" name="nombre"
               value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
        <jsp:doBody/>
        <button class="btn btn-primary" type="submit">Guardar</button>
        <c:if test="${editando}">
            <a class="btn btn-outline-secondary" href="<c:url value="${ruta}"/>">Volver</a>
        </c:if>
    </form>
</details>
