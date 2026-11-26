<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Mascotas"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <div class="col-lg-4">
        <c:set var="editando" value="${not empty registro}"/>
        <h2 class="h5">${editando ? 'Editar registro' : 'Nueva mascota'}</h2>
        <form class="mb-4"
              action="${base}/mascotas/${editando ? 'actualizar' : 'guardar'}" method="post">
            <label for="nombre">Nombre</label>
            <input class="form-control mb-3" id="nombre" name="nombre"
                   value="<c:out value="${registro.nombre}"/>" maxlength="120" required>

            <label for="clienteId">Propietario</label>
            <select class="form-select mb-3" id="clienteId" name="clienteId" ${editando ? 'disabled' : 'required'}>
                <option value="">Seleccionar</option>
                <c:forEach items="${clientes}" var="cliente">
                    <option value="${cliente.id}" ${cliente.id == registro.cliente.id ? 'selected' : ''}>
                        <c:out value="${cliente.nombre}"/>
                    </option>
                </c:forEach>
            </select>

            <button class="btn btn-primary" type="submit">Guardar</button>
            <c:if test="${editando}">
                <input type="hidden" name="id" value="${registro.id}">
                <a class="btn btn-outline-secondary" href="${base}/mascotas">Volver</a>
            </c:if>
        </form>
    </div>
    <div class="col-lg-8">
        <h2 class="h5">Consulta de mascotas</h2>
        <c:if test="${empty registros}">
            <p>No hay registros.</p>
        </c:if>
        <div class="table-responsive">
            <table class="table table-sm align-middle">
                <thead>
                    <tr>
                        <th scope="col">Nombre</th>
                        <th scope="col">Propietario</th>
                        <th scope="col">Estado</th>
                        <th scope="col">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${registros}" var="fila">
                        <tr>
                            <td><c:out value="${fila.nombre}"/></td>
                            <td><c:out value="${fila.cliente.nombre}"/></td>
                            <td>${fila.activo ? 'Activa' : 'Inactiva'}</td>
                            <td class="text-nowrap">
                                <a class="btn btn-sm btn-outline-secondary" href="${base}/mascotas?editar=${fila.id}">Editar</a>
                                <c:if test="${fila.activo}">
                                    <form class="d-inline" action="${base}/mascotas/desactivar" method="post"
                                          onsubmit="return confirm('¿Desactivar este registro?')">
                                        <button class="btn btn-sm btn-outline-secondary" name="id" value="${fila.id}">Desactivar</button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%@ include file="componentes/footer.jspf" %>
