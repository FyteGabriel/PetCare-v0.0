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
                        <strong>
                            <c:out value="${confirmar.nombre}"/>
                        </strong>? Se conservará el historial.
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
                        <form
                            action="${pageContext.request.contextPath}/clientes/${empty registro ? 'guardar' : 'actualizar'}"
                            method="post"
                        >
                            <c:if test="${not empty registro}">
                                <input type="hidden" name="id" value="${registro.id}">
                            </c:if>
                            <div class="mb-3">
                                <label class="form-label" for="clientes-nombre">Nombres</label>
                                <input
                                    class="form-control"
                                    id="clientes-nombre"
                                    type="text"
                                    name="nombre"
                                    value="<c:out value="${registro.nombre}"/>"
                                    maxlength="120"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="clientes-apellidos">Apellidos</label>
                                <input
                                    class="form-control"
                                    id="clientes-apellidos"
                                    type="text"
                                    name="apellidos"
                                    value="<c:out value="${registro.apellidos}"/>"
                                    maxlength="120"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="clientes-telefono">Teléfono</label>
                                <input
                                    class="form-control"
                                    id="clientes-telefono"
                                    type="text"
                                    name="telefono"
                                    pattern="9[0-9]{8}"
                                    inputmode="numeric"
                                    title="Celular de nueve dígitos, empieza con 9"
                                    value="<c:out value="${registro.telefono}"/>"
                                    maxlength="30"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="clientes-correo">Correo</label>
                                <input
                                    class="form-control"
                                    id="clientes-correo"
                                    type="email"
                                    name="correo"
                                    value="<c:out value="${registro.correo}"/>"
                                    maxlength="180"
                                    required
                                >
                            </div>
                            <div class="form-check mb-3">
                                <input
                                    class="form-check-input"
                                    id="clientes-vip"
                                    type="checkbox"
                                    name="vip"
                                    value="true"
                                    ${registro.vip ? 'checked' : ''}
                                >
                                <label class="form-check-label" for="clientes-vip">Cliente VIP</label>
                            </div>
                            <div class="d-flex gap-2">
                                <button class="btn btn-primary" type="submit">
                                    ${empty registro ? 'Registrar' : 'Guardar cambios'}
                                </button>
                                <c:if test="${not empty registro}">
                                    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/clientes">
                                        Cancelar edición
                                    </a>
                                </c:if>
                            </div>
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
                                        <th scope="col">Nombres</th>
                                        <th scope="col">Apellidos</th>
                                        <th scope="col">Teléfono</th>
                                        <th scope="col">Correo</th>
                                        <th scope="col">VIP</th>
                                        <th scope="col">Estado</th>
                                        <th scope="col">Acciones</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:choose>
                                        <c:when test="${empty registros}">
                                            <tr>
                                                <td colspan="7" class="text-secondary py-3">No hay registros todavía.</td>
                                            </tr>
                                        </c:when>
                                        <c:otherwise>
                                            <c:forEach items="${registros}" var="fila">
                                                <tr data-record>
                                                    <td>
                                                        <c:out value="${fila.nombre}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.apellidos}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.telefono}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.correo}"/>
                                                    </td>
                                                    <td>${fila.vip ? 'Sí' : 'No'}</td>
                                                    <td>
                                                        <span
                                                            class="badge ${fila.activo ? 'text-bg-light border' : 'text-bg-secondary'}"
                                                        >
                                                            ${fila.activo ? 'Activo' : 'Inactivo'}
                                                        </span>
                                                    </td>
                                                    <td class="text-nowrap">
                                                        <a
                                                            class="btn btn-sm btn-outline-secondary"
                                                            href="${pageContext.request.contextPath}/clientes?editar=${fila.id}"
                                                        >
                                                            Editar
                                                        </a>
                                                        <c:if test="${fila.activo}">
                                                            <a
                                                                class="btn btn-sm btn-outline-danger"
                                                                href="${pageContext.request.contextPath}/clientes?desactivar=${fila.id}"
                                                            >
                                                                Desactivar
                                                            </a>
                                                        </c:if>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                        </c:otherwise>
                                    </c:choose>
                                </tbody>
                            </table>
                        </div>
                        <p class="small text-secondary" role="status" data-search-status>
                        </p>
                    </div>
                </section>
            </div>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
