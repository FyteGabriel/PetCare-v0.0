<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Clientes">
    <details class="mb-3" ${not empty registro ? 'open' : ''}>
        <summary class="btn btn-primary">${empty registro ? 'Nuevo cliente' : 'Editar registro'}</summary>
        <form class="card card-body mt-2" action="${pageContext.request.contextPath}/clientes/${empty registro ? 'guardar' : 'actualizar'}" method="post">
            <c:if test="${not empty registro}"><input type="hidden" name="id" value="${registro.id}"></c:if>
            <label class="form-label" for="nombre">Nombre completo</label>
            <input class="form-control mb-3" id="nombre" name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
            <div class="form-check mb-3">
                <input class="form-check-input" id="vip" type="checkbox" name="vip" value="true" ${registro.vip ? 'checked' : ''}>
                <label class="form-check-label" for="vip">Cliente VIP</label>
            </div>
            <button class="btn btn-primary" type="submit">Guardar</button>
            <c:if test="${not empty registro}"><a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/clientes">Volver</a></c:if>
        </form>
    </details>
    <div class="table-responsive rounded border bg-white">
        <table class="table table-sm table-striped align-middle mb-0">
            <thead class="table-light"><tr><th scope="col">Nombre</th><th scope="col">VIP</th><th scope="col">Acciones</th></tr></thead>
            <tbody>
                <c:if test="${empty registros}"><tr><td colspan="3">No hay registros.</td></tr></c:if>
                <c:forEach items="${registros}" var="fila">
                    <tr>
                        <td><c:out value="${fila.nombre}"/></td>
                        <td>${fila.vip ? 'Sí' : 'No'}</td>
                        <td class="text-nowrap">
                            <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/clientes?editar=${fila.id}">Editar</a>
                            <form class="d-inline" action="${pageContext.request.contextPath}/clientes/eliminar" method="post">
                                <input type="hidden" name="id" value="${fila.id}">
                                <button class="btn btn-sm btn-outline-danger" type="submit" onclick="return confirm('¿Eliminar este registro?')">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</pet:pagina>
