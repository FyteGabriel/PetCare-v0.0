<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Servicios"/><%@ include file="componentes/cabecera.jspf" %>
<c:set var="editando" value="${not empty registro}"/>
<form action="${base}/servicios/${editando ? 'actualizar' : 'guardar'}" method="post" class="bg-white p-3 rounded-3 shadow-sm mb-3">
    Nombre: <input name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
    Categoría:
    <select name="categoriaId" required>
        <option value="">Seleccionar</option>
        <c:forEach items="${categorias}" var="op">
            <option value="${op.id}" ${op.id == registro.categoria.id ? 'selected' : ''}><c:out value="${op.nombre}"/></option>
        </c:forEach>
    </select>
    Precio S/: <input name="precio" type="number" min="0.01" max="9999999999.99" step="0.01" value="${registro.precio}" required>
    <button>Guardar</button>
    <c:if test="${editando}"><input type="hidden" name="id" value="${registro.id}"> <a href="${base}/servicios">Volver</a></c:if>
</form>
<table class="table table-sm shadow-sm">
    <tr><th>Nombre</th><th>Categoría</th><th>Precio S/</th><th>Estado</th><th>Acciones</th></tr>
    <c:forEach items="${registros}" var="fila">
        <tr>
            <td><c:out value="${fila.nombre}"/></td>
            <td><c:out value="${fila.categoria.nombre}"/></td>
            <td>${fila.precio}</td>
            <td>${fila.activo ? 'Activo' : 'Inactivo'}</td>
            <td>
                <a href="${base}/servicios?editar=${fila.id}">Editar</a>
                <c:if test="${fila.activo}">
                    <form class="d-inline" action="${base}/servicios/desactivar" method="post">
                        <button name="id" value="${fila.id}">Desactivar</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="componentes/pie.jspf" %>
