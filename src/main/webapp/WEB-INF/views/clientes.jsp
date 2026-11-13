<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <title>Clientes · PetCare</title>
    <%@ include file="componentes/head.jsp" %>
</head>
<body class="bg-light">
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/menu.jsp" %>
<main class="container py-4">
    <h1 class="h3 mb-4">Clientes</h1>
    <%@ include file="componentes/mensajes.jsp" %>
    <div class="row g-4">
        <section class="col-lg-4">
            <form class="bg-white border rounded p-3" action="${pageContext.request.contextPath}/clientes/${empty registro ? 'guardar' : 'actualizar'}" method="post">
                <h2 class="h5">${empty registro ? 'Registrar' : 'Editar'} cliente</h2>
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
        </section>
        <section class="col-lg-8">
            <div class="bg-white border rounded p-3">
                <h2 class="h5">Registros</h2>
                <div class="table-responsive">
                    <table class="table table-sm align-middle mb-0">
                        <thead><tr><th scope="col">Nombre</th><th scope="col">VIP</th><th scope="col">Acciones</th></tr></thead>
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
            </div>
        </section>
    </div>
</main>
<%@ include file="componentes/footer.jsp" %>
</body>
</html>
