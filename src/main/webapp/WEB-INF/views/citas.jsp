<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Citas y atención"/>
<%@ include file="componentes/inicio.jspf" %>

<c:if test="${not empty registro}">
    <c:set var="programada" value="${registro.estado == 'PROGRAMADA'}"/>
    <section class="mb-4">
        <h2 class="h5">${programada ? 'Registrar atención' : 'Detalle de cita'}</h2>
        <p><c:out value="${registro.mascota.nombre}"/> · ${registro.turno}</p>
        <c:choose>
            <c:when test="${programada}">
                <form action="${base}/citas/atender" method="post">
                    <input type="hidden" name="id" value="${registro.id}">
                    <label for="diagnostico">Diagnóstico</label>
                    <textarea class="form-control mb-3" id="diagnostico" name="diagnostico"
                              rows="3" maxlength="1000" required></textarea>
                    <button class="btn btn-primary" type="submit">Guardar atención</button>
                </form>
            </c:when>
            <c:otherwise>
                <p class="mb-1">Estado: ${registro.estado}</p>
                <c:if test="${not empty registro.diagnostico}">
                    <p><c:out value="${registro.diagnostico}"/></p>
                </c:if>
                <p>Las citas cerradas no se pueden atender ni cancelar.</p>
            </c:otherwise>
        </c:choose>
        <a class="btn btn-link px-0" href="${base}/citas">Volver a la agenda</a>
    </section>
</c:if>

<h2 class="h5">Nueva cita</h2>
<p class="form-text">
    Urgencias tiene un recargo del 20 %. Se aplica un solo descuento por prioridad
    VIP (15 %), bienvenida (10 %) o familia (5 %).
    Cada cinco atenciones con costo permiten un Control gratuito.
</p>
<form class="mb-4" action="${base}/citas/guardar" method="post">
    <label for="mascotaId">Mascota</label>
    <select class="form-select mb-3" id="mascotaId" name="mascotaId" required>
        <option value="">Seleccionar</option>
        <c:forEach items="${mascotasActivas}" var="mascota">
            <option value="${mascota.id}">
                <c:out value="${mascota.nombre}"/>${mascota.cliente.vip ? ' · VIP' : ''}
            </option>
        </c:forEach>
    </select>
    <label for="servicioId">Servicio</label>
    <select class="form-select mb-3" id="servicioId" name="servicioId" required>
        <option value="">Seleccionar</option>
        <c:forEach items="${serviciosActivos}" var="servicio">
            <option value="${servicio.id}">
                <c:out value="${servicio.nombre}"/> · S/ ${servicio.precio}
            </option>
        </c:forEach>
    </select>
    <label for="turno">Fecha y hora</label>
    <input class="form-control mb-2" id="turno" name="turno" type="datetime-local" value="${turnoSugerido}" required>
    <p class="form-text">Turnos futuros a la hora en punto o a la media hora.</p>
    <button class="btn btn-primary" type="submit">Agendar cita</button>
</form>

<c:if test="${empty registros}">
    <p>No hay citas.</p>
</c:if>
<div class="table-responsive">
    <table class="table table-striped">
        <thead>
            <tr>
                <th scope="col">Turno</th>
                <th scope="col">Mascota</th>
                <th scope="col">Servicio</th>
                <th scope="col">Monto S/</th>
                <th scope="col">Estado</th>
                <th scope="col">Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${registros}" var="cita">
                <c:set var="programada" value="${cita.estado == 'PROGRAMADA'}"/>
                <tr>
                    <td class="text-nowrap">${cita.turno}</td>
                    <td><c:out value="${cita.mascota.nombre}"/></td>
                    <td><c:out value="${cita.servicio.nombre}"/></td>
                    <td>${cita.montoFinal}</td>
                    <td><c:out value="${cita.estado}"/></td>
                    <td class="text-nowrap">
                        <a class="btn btn-sm btn-outline-secondary" href="${base}/citas?editar=${cita.id}">
                            ${programada ? 'Atender' : 'Ver'}
                        </a>
                        <c:if test="${programada}">
                            <form class="d-inline" action="${base}/citas/cancelar" method="post"
                                  onsubmit="return confirm('¿Cancelar esta cita?')">
                                <button class="btn btn-sm btn-outline-danger" name="id" value="${cita.id}">Cancelar</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="componentes/footer.jspf" %>
