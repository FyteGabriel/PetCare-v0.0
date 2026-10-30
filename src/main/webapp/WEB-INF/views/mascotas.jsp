<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Mascotas · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-4">Mascotas</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <c:if test="${not empty confirmar}">
                <div class="alert alert-warning">
                    <p>
                        ¿Desactivar
                        <strong>
                            <c:out value="${confirmar.nombre}"/>
                        </strong>? Se conservará el historial.
                    </p>
                    <form action="${pageContext.request.contextPath}/mascotas/desactivar" method="post" class="d-flex gap-2">
                        <input type="hidden" name="id" value="${confirmar.id}">
                        <button class="btn btn-sm btn-danger" type="submit">Confirmar baja</button>
                        <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/mascotas">Volver</a>
                    </form>
                </div>
            </c:if>
            <div class="row g-4">
                <section class="col-lg-4">
                    <div class="panel">
                        <h2 class="h5">${empty registro ? 'Registrar mascota' : 'Editar mascota'}</h2>
                        <form
                            action="${pageContext.request.contextPath}/mascotas/${empty registro ? 'guardar' : 'actualizar'}"
                            method="post"
                        >
                            <c:if test="${not empty registro}">
                                <input type="hidden" name="id" value="${registro.id}">
                            </c:if>
                            <div class="mb-3">
                                <label class="form-label" for="mascotas-clienteId">Cliente</label>
                                <select class="form-select" id="mascotas-clienteId" name="clienteId" required>
                                    <option value="">Seleccionar</option>
                                    <c:forEach items="${clientes}" var="opcion">
                                        <c:if test="${opcion.activo}">
                                            <option value="${opcion.id}" ${opcion.id == registro.cliente.id ? 'selected' : ''}>
                                                <c:out value="${opcion.nombre}"/>
                                            </option>
                                        </c:if>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="mascotas-nombre">Nombre</label>
                                <input
                                    class="form-control"
                                    id="mascotas-nombre"
                                    type="text"
                                    name="nombre"
                                    value="<c:out value="${registro.nombre}"/>"
                                    maxlength="120"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="mascotas-especie">Especie</label>
                                <input
                                    class="form-control"
                                    id="mascotas-especie"
                                    type="text"
                                    name="especie"
                                    value="<c:out value="${registro.especie}"/>"
                                    maxlength="80"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="mascotas-raza">Raza</label>
                                <input
                                    class="form-control"
                                    id="mascotas-raza"
                                    type="text"
                                    name="raza"
                                    value="<c:out value="${registro.raza}"/>"
                                    maxlength="100"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="mascotas-fechaNacimiento">Fecha de nacimiento</label>
                                <input
                                    class="form-control"
                                    id="mascotas-fechaNacimiento"
                                    type="date"
                                    name="fechaNacimiento"
                                    value="<c:out value="${registro.fechaNacimiento}"/>"
                                    required
                                >
                            </div>
                            <div class="d-flex gap-2">
                                <button class="btn btn-primary" type="submit">
                                    ${empty registro ? 'Registrar' : 'Guardar cambios'}
                                </button>
                                <c:if test="${not empty registro}">
                                    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/mascotas">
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
                                        <th scope="col">Nombre</th>
                                        <th scope="col">Especie</th>
                                        <th scope="col">Raza</th>
                                        <th scope="col">Nacimiento</th>
                                        <th scope="col">Cliente</th>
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
                                                        <c:out value="${fila.especie}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.raza}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.fechaNacimiento}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.cliente.nombre}"/>
                                                    </td>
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
                                                            href="${pageContext.request.contextPath}/mascotas?editar=${fila.id}"
                                                        >
                                                            Editar
                                                        </a>
                                                        <c:if test="${fila.activo}">
                                                            <a
                                                                class="btn btn-sm btn-outline-danger"
                                                                href="${pageContext.request.contextPath}/mascotas?desactivar=${fila.id}"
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
