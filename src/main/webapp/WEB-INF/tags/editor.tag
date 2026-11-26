<%@ tag pageEncoding="UTF-8" body-content="scriptless" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="ruta" required="true" %>
<%@ attribute name="tituloNuevo" required="true" %>
<%@ attribute name="etiquetaNombre" required="true" %>
<c:set var="registro" value="${requestScope.registro}"/>
<c:set var="editando" value="${not empty registro}"/>
<h2 class="h5">${editando ? 'Editar registro' : tituloNuevo}</h2>
<form action="${ruta}/${editando ? 'actualizar' : 'guardar'}" method="post">
    <label for="nombre">${etiquetaNombre}</label>
    <input class="form-control mb-3" id="nombre" name="nombre"
           value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
    <jsp:doBody/>
    <button class="btn btn-primary">Guardar</button>
    <c:if test="${editando}">
        <input type="hidden" name="id" value="${registro.id}">
        <a class="btn btn-outline-secondary" href="${ruta}">Volver</a>
    </c:if>
</form>
