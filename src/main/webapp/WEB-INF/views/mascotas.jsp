<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Mascotas">
    <pet:editor ruta="/mascotas" nuevo="Nueva mascota" registro="${registro}">
        <c:choose>
            <c:when test="${empty registro}">
                <label class="form-label" for="clienteId">Propietario</label>
                <select class="form-select mb-3" id="clienteId" name="clienteId" required>
                    <option value="">Seleccionar</option>
                    <c:forEach items="${clientes}" var="opcion">
                        <option value="${opcion.id}"><c:out value="${opcion.nombre}"/></option>
                    </c:forEach>
                </select>
            </c:when>
            <c:otherwise>
                <p class="small">Propietario: <c:out value="${registro.cliente.nombre}"/></p>
            </c:otherwise>
        </c:choose>
    </pet:editor>
    <pet:tabla columnas="Nombre|Propietario|Estado|Acciones" vacia="${empty registros}">
        <c:forEach items="${registros}" var="fila">
            <tr>
                <td><c:out value="${fila.nombre}"/></td>
                <td><c:out value="${fila.cliente.nombre}"/></td>
                <td>${fila.activo ? 'Activa' : 'Inactiva'}</td>
                <td class="text-nowrap">
                    <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/mascotas?editar=${fila.id}">Editar</a>
                    <c:if test="${fila.activo}">
                        <pet:accion ruta="/mascotas/desactivar" id="${fila.id}" texto="Desactivar"
                                    confirmacion="¿Desactivar este registro?"/>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </pet:tabla>
</pet:pagina>
