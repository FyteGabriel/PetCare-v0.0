<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <title>Servicios · PetCare</title>
    <%@ include file="componentes/head.jsp" %>
</head>
<body class="bg-light">
<%@ include file="componentes/menu.jsp" %>
<main class="container py-4">
    <h1 class="h3 mb-4">Servicios</h1>
    <%@ include file="componentes/mensajes.jsp" %>
    <details class="petcare-editor mb-3" ${not empty registro ? 'open' : ''}>
        <summary>${empty registro ? 'Nuevo servicio' : 'Editar registro'}</summary>
        <form class="p-3" action="${pageContext.request.contextPath}/servicios/${empty registro ? 'guardar' : 'actualizar'}" method="post">
            <c:if test="${not empty registro}"><input type="hidden" name="id" value="${registro.id}"></c:if>
            <label class="form-label" for="nombre">Nombre</label>
            <input class="form-control mb-3" id="nombre" name="nombre" value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
            <label class="form-label" for="categoriaId">Categoría</label>
            <select class="form-select mb-3" id="categoriaId" name="categoriaId" required>
                <option value="">Seleccionar</option>
                <c:forEach items="${categorias}" var="opcion">
                    <option value="${opcion.id}" ${opcion.id == registro.categoria.id ? 'selected' : ''}><c:out value="${opcion.nombre}"/></option>
                </c:forEach>
            </select>
            <label class="form-label" for="precio">Precio S/</label>
            <input class="form-control mb-3" id="precio" name="precio" type="number" min="0.01"
                   max="9999999999.99" step="0.01" value="${registro.precio}" required>
            <button class="btn btn-primary" type="submit">Guardar</button>
            <c:if test="${not empty registro}"><a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/servicios">Volver</a></c:if>
        </form>
    </details>
    <section>
            <div class="bg-white border rounded p-3">
                <div class="table-responsive">
                    <table class="table table-sm align-middle mb-0">
                        <thead><tr><th scope="col">Nombre</th><th scope="col">Categoría</th><th scope="col">Precio S/</th><th scope="col">Estado</th><th scope="col">Acciones</th></tr></thead>
                        <tbody>
                            <c:if test="${empty registros}"><tr><td colspan="5">No hay registros.</td></tr></c:if>
                            <c:forEach items="${registros}" var="fila">
                                <tr>
                                    <td><c:out value="${fila.nombre}"/></td>
                                    <td><c:out value="${fila.categoria.nombre}"/></td>
                                    <td>${fila.precio}</td>
                                    <td>${fila.activo ? 'Activo' : 'Inactivo'}</td>
                                    <td class="text-nowrap">
                                        <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/servicios?editar=${fila.id}">Editar</a>
                                        <c:if test="${fila.activo}">
                                        <form class="d-inline" action="${pageContext.request.contextPath}/servicios/desactivar" method="post">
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
            </div>
    </section>
</main>
<%@ include file="componentes/footer.jsp" %>
</body>
</html>
