<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Clientes · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-4">Clientes</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <c:if test="${not empty confirmar}">
                <div class="alert alert-warning">
                    <p>
                        ¿Desactivar
                        <strong><c:out value="${confirmar.nombre}"/></strong>? Se conservará el historial.
                    </p>
                    <form action="${pageContext.request.contextPath}/clientes/desactivar" method="post" class="d-flex gap-2">
                        <input type="hidden" name="id" value="${confirmar.id}">
                        <button class="btn btn-sm btn-danger" type="submit">Confirmar baja</button>
                        <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/clientes">Volver</a>
                    </form>
                </div>
            </c:if>
            <div class="row g-4">
                <section class="col-lg-4">
                    <div class="panel">
                        <h2 class="h5">${empty registro ? 'Registrar cliente' : 'Editar cliente'}</h2>
                        <form action="${pageContext.request.contextPath}/clientes/${empty registro ? 'guardar' : 'actualizar'}" method="post">
                            <input type="hidden" name="id" value="${registro.id}">
                            <label class="form-label" for="clientes-nombre">Nombre completo</label>
                            <input class="form-control mb-3" id="clientes-nombre" type="text" name="nombre"
                                value="<c:out value="${registro.nombre}"/>" maxlength="120" required>
                            <label class="form-label" for="clientes-telefono">Teléfono</label>
                            <input class="form-control mb-3" id="clientes-telefono" type="text" name="telefono" pattern="9[0-9]{8}" inputmode="numeric" title="Celular de nueve dígitos, empieza con 9"
                                value="<c:out value="${registro.telefono}"/>" maxlength="30" required>
                            <label class="form-label" for="clientes-correo">Correo</label>
                            <input class="form-control mb-3" id="clientes-correo" type="email" name="correo"
                                value="<c:out value="${registro.correo}"/>" maxlength="180" required>
                            <div class="form-check mb-3">
                                <input class="form-check-input" id="clientes-vip" type="checkbox" name="vip" value="true" ${registro.vip ? 'checked' : ''}>
                                <label class="form-check-label" for="clientes-vip">Cliente VIP</label>
                            </div>
                            <button class="btn btn-primary" type="submit">Guardar</button>
                            <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/clientes">Limpiar</a>
                        </form>
                    </div>
                </section>
                <section class="col-lg-8">
                    <div class="panel">
                        <h2 class="h5">Listado</h2>
                        <label class="form-label small" for="buscar">Buscar registros</label>
                        <input id="buscar" class="form-control mb-3" type="search" placeholder="Escribe para buscar" data-search>
                        <div class="table-responsive">
                            <table class="table table-sm align-middle">
                                <thead>
                                    <tr>
                                        <th scope="col">Nombre completo</th>
                                        <th scope="col">Teléfono</th>
                                        <th scope="col">Correo</th>
                                        <th scope="col">VIP</th>
                                        <th scope="col">Estado</th>
                                        <th scope="col">Acciones</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:if test="${empty registros}">
                                        <tr>
                                            <td colspan="6" class="text-secondary py-3">No hay registros todavía.</td>
                                        </tr>
                                    </c:if>
                                    <c:forEach items="${registros}" var="fila">
                                        <tr data-record>
                                            <td><c:out value="${fila.nombre}"/></td>
                                            <td><c:out value="${fila.telefono}"/></td>
                                            <td><c:out value="${fila.correo}"/></td>
                                            <td>${fila.vip ? 'Sí' : 'No'}</td>
                                            <td>${fila.activo ? 'Activo' : 'Inactivo'}</td>
                                            <td class="text-nowrap">
                                                <a class="btn btn-sm btn-outline-secondary"
                                                    href="${pageContext.request.contextPath}/clientes?editar=${fila.id}">Editar</a>
                                                <c:if test="${fila.activo}">
                                                    <a class="btn btn-sm btn-outline-danger"
                                                        href="${pageContext.request.contextPath}/clientes?desactivar=${fila.id}">Desactivar</a>
                                                </c:if>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        <p class="small text-secondary" role="status" data-search-status></p>
                    </div>
                </section>
            </div>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
