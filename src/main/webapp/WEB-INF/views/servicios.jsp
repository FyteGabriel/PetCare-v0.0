<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Servicios"/>
<%@ include file="componentes/inicio.jspf" %>

<c:set var="editando" value="${not empty registro}"/>
<details class="mb-3" ${editando ? 'open' : ''}>
    <summary class="btn btn-primary">${editando ? 'Editar registro' : 'Nuevo servicio'}</summary>
    <form class="border rounded bg-white p-3 mt-2"
          action="${base}/servicios/${editando ? 'actualizar' : 'guardar'}" method="post">
        <c:if test="${editando}">
            <input type="hidden" name="id" value="${registro.id}">
        </c:if>

        <label class="form-label" for="nombre">Nombre</label>
        <input class="form-control mb-3" id="nombre" name="nombre"
               value="<c:out value="${registro.nombre}"/>" maxlength="120" required>

        <label class="form-label" for="categoriaId">Categoría</label>
        <select class="form-select mb-3" id="categoriaId" name="categoriaId" required>
            <option value="">Seleccionar</option>
            <c:forEach items="${categorias}" var="opcion">
                <option value="${opcion.id}" ${opcion.id == registro.categoria.id ? 'selected' : ''}>
                    <c:out value="${opcion.nombre}"/>
                </option>
            </c:forEach>
        </select>
        <label class="form-label" for="precio">Precio S/</label>
        <input class="form-control mb-3" id="precio" name="precio" type="number" min="0.01"
               max="9999999999.99" step="0.01" value="${registro.precio}" required>

        <button class="btn btn-primary" type="submit">Guardar</button>
        <c:if test="${editando}">
            <a class="btn btn-outline-secondary" href="${base}/servicios">Volver</a>
        </c:if>
    </form>
</details>

<div class="table-responsive">
    <table class="table table-sm table-striped align-middle">
        <thead>
            <tr>
                <th scope="col">Nombre</th>
                <th scope="col">Categoría</th>
                <th scope="col">Precio S/</th>
                <th scope="col">Estado</th>
                <th scope="col">Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:if test="${empty registros}">
                <tr><td colspan="5">No hay registros.</td></tr>
            </c:if>
            <c:forEach items="${registros}" var="fila">
                <tr>
                    <td><c:out value="${fila.nombre}"/></td>
                    <td><c:out value="${fila.categoria.nombre}"/></td>
                    <td>${fila.precio}</td>
                    <td>${fila.activo ? 'Activo' : 'Inactivo'}</td>
                    <td class="text-nowrap">
                        <a class="btn btn-sm btn-outline-secondary" href="${base}/servicios?editar=${fila.id}">Editar</a>
                        <c:if test="${fila.activo}">
                            <form class="d-inline" action="${base}/servicios/desactivar" method="post"
                                  onsubmit="return confirm('¿Desactivar este registro?')">
                                <input type="hidden" name="id" value="${fila.id}">
                                <button class="btn btn-sm btn-outline-danger" type="submit">Desactivar</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="componentes/footer.jspf" %>
