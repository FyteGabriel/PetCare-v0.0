<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Citas y atención · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-4">Citas y atención</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <c:if test="${not empty registro}">
                <section class="border rounded p-3 mb-4">
                    <h2 class="h5">Registrar atención</h2>
                    <p>
                        <c:out value="${registro.mascota.nombre}"/>
                        · ${registro.fecha} ${registro.hora}
                    </p>
                    <form action="${pageContext.request.contextPath}/citas/atender" method="post">
                        <input type="hidden" name="id" value="${registro.id}">
                        <label class="form-label" for="diagnostico">Diagnóstico</label>
                        <textarea
                            class="form-control mb-3"
                            id="diagnostico"
                            name="diagnostico"
                            minlength="10"
                            maxlength="1000"
                            rows="3"
                            required
                        >
                        </textarea>
                        <button class="btn btn-primary" type="submit">Marcar como atendida</button>
                        <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/citas">Volver</a>
                    </form>
                </section>
            </c:if>
            <c:if test="${not empty confirmar}">
                <div class="alert alert-warning">
                    <p>
                        ¿Cancelar la cita de
                        <c:out value="${confirmar.mascota.nombre}"/>
                        del ${confirmar.fecha} ${confirmar.hora}?
                    </p>
                    <form action="${pageContext.request.contextPath}/citas/cancelar" method="post">
                        <input name="id" type="hidden" value="${confirmar.id}">
                        <button class="btn btn-sm btn-danger" type="submit">Confirmar cancelación</button>
                        <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/citas">Volver</a>
                    </form>
                </div>
            </c:if>
            <div class="row g-4">
                <section class="col-lg-4">
                    <div class="panel">
                        <h2 class="h5">Programar cita</h2>
                        <form action="${pageContext.request.contextPath}/citas/guardar" method="post">
                            <div class="mb-3">
                                <label class="form-label" for="citas-fecha">Fecha</label>
                                <input
                                    class="form-control"
                                    id="citas-fecha"
                                    type="date"
                                    name="fecha"
                                    value="<c:out value="${nueva.fecha}"/>"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="citas-hora">Hora</label>
                                <input
                                    class="form-control"
                                    id="citas-hora"
                                    type="time"
                                    min="08:00"
                                    max="17:30"
                                    step="1800"
                                    name="hora"
                                    value="<c:out value="${nueva.hora}"/>"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="citas-motivo">Motivo</label>
                                <input
                                    class="form-control"
                                    id="citas-motivo"
                                    type="text"
                                    name="motivo"
                                    value="<c:out value="${nueva.motivo}"/>"
                                    maxlength="300"
                                    required
                                >
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="citas-mascotaId">Mascota</label>
                                <select class="form-select" id="citas-mascotaId" name="mascotaId" required>
                                    <option value="">Seleccionar</option>
                                    <c:forEach items="${mascotas}" var="opcion">
                                        <c:if test="${opcion.activo and opcion.cliente.activo}">
                                            <option value="${opcion.id}" ${opcion.id == registro.mascota.id ? 'selected' : ''}>
                                                <c:out value="${opcion.nombre}"/>
                                            </option>
                                        </c:if>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label class="form-label" for="citas-servicioId">Servicio</label>
                                <select class="form-select" id="citas-servicioId" name="servicioId" required>
                                    <option value="">Seleccionar</option>
                                    <c:forEach items="${servicios}" var="opcion">
                                        <c:if test="${opcion.activo and opcion.categoria.activo}">
                                            <option value="${opcion.id}" ${opcion.id == registro.servicio.id ? 'selected' : ''}>
                                                <c:out value="${opcion.nombre}"/>
                                            </option>
                                        </c:if>
                                    </c:forEach>
                                </select>
                            </div>
                            <p class="small text-secondary">
                                Turnos de 30 minutos, de 08:00 a 17:30. Reserva hasta 90 días por adelantado. Se calcula 15% para VIP o 10% en fin de semana para clientes regulares. No se acumulan.
                            </p>
                            <button class="btn btn-primary" type="submit">Agendar cita</button>
                        </form>
                    </div>
                </section>
                <section class="col-lg-8">
                    <div class="panel">
                        <h2 class="h5">Listado</h2>
                        <label class="form-label small" for="buscar">Buscar citas</label>
                        <input
                            id="buscar"
                            class="form-control mb-3"
                            data-search
                            type="search"
                            placeholder="Mascota, servicio, estado..."
                        >
                        <div class="table-responsive">
                            <table class="table table-sm align-middle">
                                <thead>
                                    <tr>
                                        <th>Fecha y hora</th>
                                        <th>Mascota</th>
                                        <th>Servicio</th>
                                        <th>Motivo</th>
                                        <th>Descuento</th>
                                        <th>Monto S/</th>
                                        <th>Estado</th>
                                        <th>Diagnóstico</th>
                                        <th>Acciones</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:choose>
                                        <c:when test="${empty registros}">
                                            <tr>
                                                <td colspan="9">No hay citas todavía.</td>
                                            </tr>
                                        </c:when>
                                        <c:otherwise>
                                            <c:forEach items="${registros}" var="fila">
                                                <tr data-record>
                                                    <td class="text-nowrap">${fila.fecha} ${fila.hora}</td>
                                                    <td>
                                                        <c:out value="${fila.mascota.nombre}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.servicio.nombre}"/>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.motivo}"/>
                                                    </td>
                                                    <td>${fila.descuentoPct}%</td>
                                                    <td>${fila.montoFinal}</td>
                                                    <td>
                                                        <span class="badge text-bg-light border">${fila.estado}</span>
                                                    </td>
                                                    <td>
                                                        <c:out value="${fila.diagnostico}"/>
                                                    </td>
                                                    <td class="text-nowrap">
                                                        <c:if test="${fila.estado == 'PROGRAMADA'}">
                                                            <a
                                                                class="btn btn-sm btn-outline-secondary"
                                                                href="${pageContext.request.contextPath}/citas?editar=${fila.id}"
                                                            >
                                                                Atender
                                                            </a>
                                                            <a
                                                                class="btn btn-sm btn-outline-danger"
                                                                href="${pageContext.request.contextPath}/citas?desactivar=${fila.id}"
                                                            >
                                                                Cancelar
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
