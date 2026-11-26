<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<c:set var="titulo" value="Atención"/>
<%@ include file="componentes/inicio.jspf" %>

<c:if test="${not empty registro}">
    <%@ include file="componentes/detalle-atencion.jspf" %>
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
