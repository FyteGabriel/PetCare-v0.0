<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Mascotas"/><%@ include file="componentes/cabecera.jspf" %>
<c:set var="editando" value="${not empty registro}"/>
<form action="${base}/mascotas/${editando ? 'actualizar' : 'guardar'}" method="post" class="bg-white p-3 rounded-3 shadow-sm mb-3">
    Nombre: <input name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
    Propietario:
    <select name="clienteId" ${editando ? 'disabled' : 'required'}>
        <option value="">Seleccionar</option>
        <c:forEach items="${clientes}" var="c">
            <option value="${c.id}" ${c.id == registro.cliente.id ? 'selected' : ''}><c:out value="${c.nombre}"/></option>
        </c:forEach>
    </select>
    <button>Guardar</button>
    <c:if test="${editando}"><input type="hidden" name="id" value="${registro.id}"> <a href="${base}/mascotas">Volver</a></c:if>
</form>
<table class="table table-sm shadow-sm">
    <tr><th>Nombre</th><th>Propietario</th><th>Estado</th><th>Acciones</th></tr>
    <c:forEach items="${registros}" var="fila">
        <tr>
            <td><c:out value="${fila.nombre}"/></td>
            <td><c:out value="${fila.cliente.nombre}"/></td>
            <td>${fila.activo ? 'Activa' : 'Inactiva'}</td>
            <td>
                <a href="${base}/mascotas?editar=${fila.id}">Editar</a>
                <c:if test="${fila.activo}">
                    <form class="d-inline" action="${base}/mascotas/desactivar" method="post">
                        <button name="id" value="${fila.id}">Desactivar</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="componentes/pie.jspf" %>
