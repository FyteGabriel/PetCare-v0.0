<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Atención"/><%@ include file="componentes/cabecera.jspf" %>
<c:if test="${not empty registro}">
    <div class="bg-white p-3 rounded-3 shadow-sm mb-3">
        <b><c:out value="${registro.mascota.nombre}"/> - ${registro.turno()}</b> (<c:out value="${registro.estado}"/>)
        <c:if test="${registro.estado == 'PROGRAMADA'}">
            <form action="${base}/atencion/atender" method="post" class="mt-2">
                <input type="hidden" name="id" value="${registro.id}">
                Diagnóstico: <input name="diagnostico" maxlength="1000" required>
                <button>Guardar atención</button>
                <a href="${base}/atencion">Volver</a>
            </form>
        </c:if>
        <c:if test="${registro.estado != 'PROGRAMADA'}">
            <p class="mb-0 mt-1"><c:out value="${registro.diagnostico}"/> <a href="${base}/atencion">Volver</a></p>
        </c:if>
    </div>
</c:if>
<table class="table table-sm shadow-sm">
    <tr><th>Turno</th><th>Mascota</th><th>Servicio</th><th>Monto S/</th><th>Estado</th><th>Acciones</th></tr>
    <c:forEach items="${registros}" var="f">
        <tr>
            <td>${f.turno()}</td>
            <td><c:out value="${f.mascota.nombre}"/></td>
            <td><c:out value="${f.servicio.nombre}"/></td>
            <td>${f.montoFinal}</td>
            <td><c:out value="${f.estado}"/></td>
            <td>
                <a href="${base}/atencion?editar=${f.id}">${f.estado == 'PROGRAMADA' ? 'Atender' : 'Ver'}</a>
                <c:if test="${f.estado == 'PROGRAMADA'}">
                    <form class="d-inline" action="${base}/atencion/cancelar" method="post"><button name="id" value="${f.id}">Cancelar</button></form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="componentes/pie.jspf" %>
