<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Clientes"/><%@ include file="componentes/cabecera.jspf" %>
<c:set var="editando" value="${not empty registro}"/>
<form action="${base}/clientes/${editando ? 'actualizar' : 'guardar'}" method="post" class="bg-white p-3 rounded-3 shadow-sm mb-3">
    Nombre: <input name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
    <label><input type="checkbox" name="vip" value="true" ${registro.vip ? 'checked' : ''}> VIP</label>
    <button>Guardar</button>
    <c:if test="${editando}"><input type="hidden" name="id" value="${registro.id}"> <a href="${base}/clientes">Volver</a></c:if>
</form>
<table class="table table-sm shadow-sm">
    <tr><th>Nombre</th><th>VIP</th><th>Acciones</th></tr>
    <c:forEach items="${registros}" var="fila">
        <tr>
            <td><c:out value="${fila.nombre}"/></td>
            <td>${fila.vip ? 'Sí' : 'No'}</td>
            <td>
                <a href="${base}/clientes?editar=${fila.id}">Editar</a>
                <form class="d-inline" action="${base}/clientes/eliminar" method="post">
                    <button name="id" value="${fila.id}">Eliminar</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="componentes/pie.jspf" %>
