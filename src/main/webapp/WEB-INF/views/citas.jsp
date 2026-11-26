<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Citas y atención"/><%@ include file="componentes/cabecera.jspf" %>
<form action="${base}/citas" method="get" class="mb-2">
    Fecha: <input name="fecha" type="date" value="${fecha}" required>
    <button>Ver horarios</button>
</form>
<form action="${base}/citas/guardar" method="post" class="mb-3">
    <p>
        Mascota:
        <select name="mascotaId" required>
            <option value="">Seleccionar</option>
            <c:forEach items="${mascotasActivas}" var="m">
                <option value="${m.id}"><c:out value="${m.nombre}"/>${m.cliente.vip ? ' (VIP)' : ''}</option>
            </c:forEach>
        </select>
        Servicio:
        <select name="servicioId" required>
            <option value="">Seleccionar</option>
            <c:forEach items="${serviciosActivos}" var="s">
                <option value="${s.id}"><c:out value="${s.nombre}"/> - S/ ${s.precio}</option>
            </c:forEach>
        </select>
    </p>
    <p>
        Horarios (${fecha}):
        <c:if test="${empty horarios}">No quedan turnos libres.</c:if>
        <c:forEach items="${horarios}" var="h">
            <label class="me-2"><input type="radio" name="turno" value="${h}" required> ${h.toLocalTime()}</label>
        </c:forEach>
    </p>
    <button ${empty horarios ? 'disabled' : ''}>Agendar cita</button>
</form>

<c:if test="${not empty registro}">
    <div class="border p-2 mb-3">
        <b><c:out value="${registro.mascota.nombre}"/> - ${registro.turno()}</b>
        <c:if test="${registro.estado == 'PROGRAMADA'}">
            <form action="${base}/citas/atender" method="post" class="mt-2">
                <input type="hidden" name="id" value="${registro.id}">
                Diagnóstico: <input name="diagnostico" maxlength="1000" required>
                <button>Guardar atención</button>
            </form>
        </c:if>
        <c:if test="${registro.estado != 'PROGRAMADA'}">
            <p class="mb-0">Estado: ${registro.estado} <c:if test="${not empty registro.diagnostico}">| <c:out value="${registro.diagnostico}"/></c:if></p>
        </c:if>
        <a href="${base}/citas">Volver</a>
    </div>
</c:if>

<table class="table table-sm">
    <tr><th>Turno</th><th>Mascota</th><th>Servicio</th><th>Monto S/</th><th>Estado</th><th>Acciones</th></tr>
    <c:forEach items="${registros}" var="fila">
        <c:set var="programada" value="${fila.estado == 'PROGRAMADA'}"/>
        <tr>
            <td>${fila.turno()}</td>
            <td><c:out value="${fila.mascota.nombre}"/></td>
            <td><c:out value="${fila.servicio.nombre}"/></td>
            <td>${fila.montoFinal}</td>
            <td><c:out value="${fila.estado}"/></td>
            <td>
                <a href="${base}/citas?editar=${fila.id}">${programada ? 'Atender' : 'Ver'}</a>
                <c:if test="${programada}">
                    <form class="d-inline" action="${base}/citas/cancelar" method="post">
                        <button name="id" value="${fila.id}">Cancelar</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>
<%@ include file="componentes/pie.jspf" %>
