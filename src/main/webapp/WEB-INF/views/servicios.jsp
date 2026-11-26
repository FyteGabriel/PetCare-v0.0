<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<c:set var="titulo" value="Servicios"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <div class="col-lg-4">
        <pet:editor ruta="${base}/servicios" tituloNuevo="Nuevo servicio" etiquetaNombre="Nombre">
            <label for="categoriaId">Categoría</label>
            <select class="form-select mb-3" id="categoriaId" name="categoriaId" required>
                <option value="">Seleccionar</option>
                <c:forEach items="${categorias}" var="opcion">
                    <option value="${opcion.id}" ${opcion.id == registro.categoria.id ? 'selected' : ''}>
                        <c:out value="${opcion.nombre}"/>
                    </option>
                </c:forEach>
            </select>
            <label for="precio">Precio S/</label>
            <input class="form-control mb-3" id="precio" name="precio" type="number" min="0.01"
                   max="9999999999.99" step="0.01" value="${registro.precio}" required>
        </pet:editor>
    </div>
    <div class="col-lg-8">
        <pet:listado titulo="Consulta de servicios" columnas="Nombre,Categoría,Precio S/,Estado,Acciones">
            <c:forEach items="${registros}" var="fila">
                <tr>
                    <td><c:out value="${fila.nombre}"/></td>
                    <td><c:out value="${fila.categoria.nombre}"/></td>
                    <td>${fila.precio}</td>
                    <td>${fila.activo ? 'Activo' : 'Inactivo'}</td>
                    <td class="text-nowrap">
                        <a class="btn btn-sm btn-outline-secondary" href="${base}/servicios?editar=${fila.id}">Editar</a>
                        <c:if test="${fila.activo}">
                            <pet:accion ruta="${base}/servicios/desactivar" id="${fila.id}" texto="Desactivar"/>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </pet:listado>
    </div>
</div>

</main>
</body>
</html>
