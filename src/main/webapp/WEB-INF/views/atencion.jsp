<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<c:set var="titulo" value="Atención"/>
<%@ include file="componentes/inicio.jspf" %>

<c:if test="${not empty registro}">
    <c:set var="programada" value="${registro.estado == 'PROGRAMADA'}"/>
    <section class="mb-4">
        <h2 class="h5">${programada ? 'Registrar atención' : 'Detalle de cita'}</h2>
        <p><c:out value="${registro.mascota.nombre}"/> · ${registro.turno}</p>
        <c:choose>
            <c:when test="${programada}">
                <form action="${base}/atencion/atender" method="post">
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
        <a class="btn btn-link px-0" href="${base}/atencion">Volver a la agenda</a>
    </section>
</c:if>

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
                <a class="btn btn-sm btn-outline-secondary" href="${base}/atencion?editar=${cita.id}">
                    ${programada ? 'Atender' : 'Ver'}
                </a>
                <c:if test="${programada}">
                    <pet:accion ruta="${base}/atencion/cancelar" id="${cita.id}" texto="Cancelar"/>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</pet:listado>
</main>
</body>
</html>
