<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Citas"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <section class="col-lg-4">
        <h2 class="h5">Nueva cita</h2>
        <form action="${base}/citas" method="get" class="mb-3">
            <label for="fecha">Fecha</label>
            <div class="input-group">
                <input class="form-control" id="fecha" name="fecha" type="date" value="${fecha}" required>
                <button class="btn btn-outline-secondary">Ver horarios</button>
            </div>
        </form>
        <form id="reserva" class="mb-4" action="${base}/citas/guardar" method="post">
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
            <button class="btn btn-primary" ${empty horarios ? 'disabled' : ''}>Agendar cita</button>
        </form>
    </section>
    <fieldset id="horarios" class="col-lg-8" data-url="${base}/citas?fecha=${fecha}">
        <legend class="h5">Horarios disponibles · ${fecha}</legend>
        <c:if test="${empty horarios}"><p>No quedan turnos libres para esta fecha.</p></c:if>
        <div class="d-flex flex-wrap gap-2">
            <c:forEach items="${horarios}" var="hora" varStatus="pos">
                <input class="btn-check" form="reserva" type="radio" name="turno"
                       id="hora-${pos.index}" value="${hora}" required>
                <label class="btn btn-outline-secondary" for="hora-${pos.index}">${hora.toLocalTime()}</label>
            </c:forEach>
        </div>
    </fieldset>
</div>

<script src="${base}/js/citas.js" defer></script>
</main>
</body>
</html>
