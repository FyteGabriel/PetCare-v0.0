<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<pet:pagina titulo="Atención">
    <c:if test="${not empty registro}">
        <%@ include file="componentes/detalle-atencion.jspf" %>
    </c:if>

    <pet:listado titulo="Agenda" columnas="Turno,Mascota,Servicio,Monto S/,Estado,Acciones">
        <c:set var="programada" value="${fila.estado == 'PROGRAMADA'}"/>
        <td class="text-nowrap">${fila.turno()}</td>
        <td><c:out value="${fila.mascota.nombre}"/></td>
        <td><c:out value="${fila.servicio.nombre}"/></td>
        <td>${fila.montoFinal}</td>
        <td><c:out value="${fila.estado}"/></td>
        <td class="text-nowrap">
            <a class="btn btn-sm btn-outline-secondary" href="${base}/atencion?editar=${fila.id}">
                ${programada ? 'Atender' : 'Ver'}
            </a>
            <c:if test="${programada}">
                <pet:accion ruta="${base}/atencion/cancelar" id="${fila.id}" texto="Cancelar"/>
            </c:if>
        </td>
    </pet:listado>
</pet:pagina>
