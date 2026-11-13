<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <title>Citas y atención · PetCare</title>
    <%@ include file="componentes/head.jsp" %>
</head>
<body class="bg-light">
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/menu.jsp" %>
<main class="container py-4">
    <h1 class="h3 mb-4">Citas y atención</h1>
    <%@ include file="componentes/mensajes.jsp" %>
    <div class="row g-4">
        <section class="col-lg-4">
            <form class="bg-white border rounded p-3" action="${pageContext.request.contextPath}/citas/guardar" method="post">
                <h2 class="h5">Programar cita</h2>
                <label class="form-label" for="mascotaId">Mascota</label>
                <select class="form-select mb-3" id="mascotaId" name="mascotaId" required>
                    <option value="">Seleccionar</option>
                    <c:forEach items="${mascotas}" var="mascota">
                        <c:if test="${mascota.activo}">
                            <option value="${mascota.id}"><c:out value="${mascota.nombre}"/>${mascota.cliente.vip ? ' · VIP' : ''}</option>
                        </c:if>
                    </c:forEach>
                </select>
                <label class="form-label" for="servicioId">Servicio</label>
                <select class="form-select mb-3" id="servicioId" name="servicioId" required>
                    <option value="">Seleccionar</option>
                    <c:forEach items="${servicios}" var="servicio">
                        <c:if test="${servicio.activo}">
                            <option value="${servicio.id}"><c:out value="${servicio.nombre}"/> · S/ ${servicio.precio}</option>
                        </c:if>
                    </c:forEach>
                </select>
                <label class="form-label" for="turno">Fecha y hora</label>
                <input class="form-control mb-2" id="turno" name="turno" type="datetime-local" value="${turnoSugerido}" required>
                <p class="form-text">Turnos futuros a la hora en punto o a la media hora.</p>
                <button class="btn btn-primary" type="submit">Agendar cita</button>
            </form>
            <c:if test="${not empty registro}">
                <section class="bg-white border rounded p-3 mt-3">
                    <h2 class="h5">${registro.estado == 'PROGRAMADA' ? 'Registrar atención' : 'Detalle de cita'}</h2>
                    <p><c:out value="${registro.mascota.nombre}"/> · ${registro.turno}</p>
                    <c:choose>
                        <c:when test="${registro.estado == 'PROGRAMADA'}">
                            <form action="${pageContext.request.contextPath}/citas/atender" method="post">
                                <input type="hidden" name="id" value="${registro.id}">
                                <label class="form-label" for="diagnostico">Diagnóstico</label>
                                <textarea class="form-control mb-3" id="diagnostico" name="diagnostico" rows="3" maxlength="1000" required></textarea>
                                <button class="btn btn-primary" type="submit">Guardar atención</button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <p class="mb-1">Estado: ${registro.estado}</p>
                            <c:if test="${not empty registro.diagnostico}"><p><c:out value="${registro.diagnostico}"/></p></c:if>
                            <p>Las citas cerradas no se pueden atender ni cancelar.</p>
                        </c:otherwise>
                    </c:choose>
                    <a class="btn btn-link px-0" href="${pageContext.request.contextPath}/citas">Volver a la agenda</a>
                </section>
            </c:if>
        </section>
        <section class="col-lg-8">
            <div class="bg-white border rounded p-3">
                <h2 class="h5">Agenda</h2>
                <div class="table-responsive">
                    <table class="table table-sm align-middle mb-0">
                        <thead><tr>
                            <th scope="col">Turno</th><th scope="col">Mascota</th><th scope="col">Servicio</th>
                            <th scope="col">Monto S/</th><th scope="col">Estado</th>
                            <th scope="col">Diagnóstico</th><th scope="col">Acciones</th>
                        </tr></thead>
                        <tbody>
                            <c:if test="${empty registros}"><tr><td colspan="7">No hay citas.</td></tr></c:if>
                            <c:forEach items="${registros}" var="cita">
                                <tr>
                                    <td class="text-nowrap">${cita.turno}</td>
                                    <td><c:out value="${cita.mascota.nombre}"/></td>
                                    <td><c:out value="${cita.servicio.nombre}"/></td>
                                    <td>${cita.montoFinal}</td>
                                    <td><span class="badge text-bg-${cita.estado == 'ATENDIDA' ? 'success' : cita.estado == 'CANCELADA' ? 'secondary' : 'primary'}">${cita.estado}</span></td>
                                    <td><c:out value="${cita.diagnostico}"/></td>
                                    <td>
                                        <c:if test="${cita.estado != 'PROGRAMADA'}">
                                            <a class="btn btn-sm btn-outline-secondary" href="?editar=${cita.id}">Ver</a>
                                        </c:if>
                                        <c:if test="${cita.estado == 'PROGRAMADA'}">
                                            <a class="btn btn-sm btn-outline-primary mb-1" href="?editar=${cita.id}">Atender</a>
                                            <form action="${pageContext.request.contextPath}/citas/cancelar" method="post">
                                                <input type="hidden" name="id" value="${cita.id}">
                                                <button class="btn btn-sm btn-outline-danger" type="submit" onclick="return confirm('¿Cancelar esta cita?')">Cancelar</button>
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
    </div>
</main>
<%@ include file="componentes/footer.jsp" %>
</body>
</html>
