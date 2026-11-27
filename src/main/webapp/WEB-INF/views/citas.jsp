<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Citas"/><%@ include file="componentes/cabecera.jspf" %>
<div class="bg-white p-3 rounded-3 shadow-sm">
<form action="${base}/citas" method="get" class="mb-3">
    Fecha: <input name="fecha" type="date" value="${fecha}" required>
    <button>Ver horarios</button>
</form>
<form action="${base}/citas/guardar" method="post">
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
</div>
<%@ include file="componentes/pie.jspf" %>
