<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Categorías"/><%@ include file="componentes/cabecera.jspf" %>
<c:set var="editando" value="${not empty registro}"/>
<form action="${base}/categorias/${editando ? 'actualizar' : 'guardar'}" method="post" class="bg-white p-3 rounded-3 shadow-sm mb-3">
    Nombre: <input name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
    <button>Guardar</button>
    <c:if test="${editando}"><input type="hidden" name="id" value="${registro.id}"> <a href="${base}/categorias">Volver</a></c:if>
</form>
<table class="table table-sm shadow-sm">
    <tr><th>Nombre</th><th>Acciones</th></tr>
    <c:forEach items="${registros}" var="fila">
        <tr>
            <td><c:out value="${fila.nombre}"/></td>
            <td>
                <a href="${base}/categorias?editar=${fila.id}">Editar</a>
                <form class="d-inline" action="${base}/categorias/eliminar" method="post">
                    <button name="id" value="${fila.id}">Eliminar</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="componentes/pie.jspf" %>
