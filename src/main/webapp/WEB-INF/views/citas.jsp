<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<c:set var="titulo" value="Citas y Atención"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <div class="col-lg-4">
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
        <form action="${base}/citas" method="get" class="mb-3">
            <label for="fecha">Fecha</label>
            <div class="input-group">
                <input class="form-control" id="fecha" name="fecha" type="date" value="${fecha}" required>
                <button class="btn btn-outline-secondary">Ver horarios</button>
            </div>
        </form>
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
            <label for="turno">Turnos libres · ${fecha}</label>
            <select class="form-select mb-3" id="turno" name="turno" required>
                <option value="">${empty horarios ? 'Sin turnos libres' : 'Seleccionar horario'}</option>
                <c:forEach items="${horarios}" var="hora">
                    <option value="${hora}">${hora.toLocalTime()}</option>
                </c:forEach>
            </select>
            <button class="btn btn-primary" type="submit" ${empty horarios ? 'disabled' : ''}>Agendar cita</button>
        </form>
    </div>
    <div class="col-lg-8">
        <pet:listado titulo="Agenda" columnas="Turno,Mascota,Servicio,Monto S/,Estado,Acciones">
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
                            <pet:accion ruta="${base}/citas/cancelar" id="${cita.id}" texto="Cancelar"/>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </pet:listado>
    </div>
</div>

</main>
</body>
</html>
