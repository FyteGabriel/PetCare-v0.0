<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Mascotas">
    <details class="mb-3" ${not empty registro ? 'open' : ''}>
        <summary class="btn btn-primary">${empty registro ? 'Nueva mascota' : 'Editar registro'}</summary>
        <form class="card card-body mt-2" action="${pageContext.request.contextPath}/mascotas/${empty registro ? 'guardar' : 'actualizar'}" method="post">
            <c:if test="${not empty registro}"><input type="hidden" name="id" value="${registro.id}"></c:if>
            <label class="form-label" for="nombre">Nombre</label>
            <input class="form-control mb-3" id="nombre" name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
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
            <button class="btn btn-primary" type="submit">Guardar</button>
            <c:if test="${not empty registro}"><a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/mascotas">Volver</a></c:if>
        </form>
    </details>
    <div class="table-responsive rounded border bg-white">
        <table class="table table-sm table-striped align-middle mb-0">
            <thead class="table-light"><tr><th scope="col">Nombre</th><th scope="col">Propietario</th><th scope="col">Estado</th><th scope="col">Acciones</th></tr></thead>
            <tbody>
                <c:if test="${empty registros}"><tr><td colspan="4">No hay registros.</td></tr></c:if>
                <c:forEach items="${registros}" var="fila">
                    <tr>
                        <td><c:out value="${fila.nombre}"/></td>
                        <td><c:out value="${fila.cliente.nombre}"/></td>
                        <td>${fila.activo ? 'Activa' : 'Inactiva'}</td>
                        <td class="text-nowrap">
                            <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/mascotas?editar=${fila.id}">Editar</a>
                            <c:if test="${fila.activo}">
                                <form class="d-inline" action="${pageContext.request.contextPath}/mascotas/desactivar" method="post">
                                    <input type="hidden" name="id" value="${fila.id}">
                                    <button class="btn btn-sm btn-outline-danger" type="submit" onclick="return confirm('¿Desactivar este registro?')">Desactivar</button>
                                </form>
                                </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</pet:pagina>
