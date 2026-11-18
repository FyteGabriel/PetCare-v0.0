<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Clientes">
    <pet:editor ruta="/clientes" nuevo="Nuevo cliente" registro="${registro}" etiquetaNombre="Nombre completo">
        <div class="form-check mb-3">
            <input class="form-check-input" id="vip" type="checkbox" name="vip" value="true" ${registro.vip ? 'checked' : ''}>
            <label class="form-check-label" for="vip">Cliente VIP</label>
        </div>
    </pet:editor>
    <pet:tabla columnas="Nombre|VIP|Acciones" vacia="${empty registros}">
        <c:forEach items="${registros}" var="fila">
            <tr>
                <td><c:out value="${fila.nombre}"/></td>
                <td>${fila.vip ? 'Sí' : 'No'}</td>
                <td class="text-nowrap">
                    <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/clientes?editar=${fila.id}">Editar</a>
                    <pet:accion ruta="/clientes/eliminar" id="${fila.id}" texto="Eliminar"
                                confirmacion="¿Eliminar este registro?"/>
                </td>
            </tr>
        </c:forEach>
    </pet:tabla>
</pet:pagina>
