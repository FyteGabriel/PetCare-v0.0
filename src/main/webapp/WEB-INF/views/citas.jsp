<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<pet:pagina titulo="Citas">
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
        <%@ include file="componentes/horarios.jspf" %>
    </div>

    <script src="${base}/js/citas.js" defer></script>
</pet:pagina>
