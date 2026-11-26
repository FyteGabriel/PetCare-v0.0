<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<c:set var="titulo" value="Mascotas"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <div class="col-lg-4">
        <pet:editor ruta="${base}/mascotas" tituloNuevo="Nueva mascota" etiquetaNombre="Nombre">
            <label for="clienteId">Propietario</label>
            <select class="form-select mb-3" id="clienteId" name="clienteId" ${not empty registro ? 'disabled' : 'required'}>
                <option value="">Seleccionar</option>
                <c:forEach items="${clientes}" var="cliente">
                    <option value="${cliente.id}" ${cliente.id == registro.cliente.id ? 'selected' : ''}>
                        <c:out value="${cliente.nombre}"/>
                    </option>
                </c:forEach>
            </select>
        </pet:editor>
    </div>
    <div class="col-lg-8">
        <pet:listado titulo="Consulta de mascotas" columnas="Nombre,Propietario,Estado,Acciones">
            <c:forEach items="${registros}" var="fila">
                <tr>
                    <td><c:out value="${fila.nombre}"/></td>
                    <td><c:out value="${fila.cliente.nombre}"/></td>
                    <td>${fila.activo ? 'Activa' : 'Inactiva'}</td>
                    <td class="text-nowrap">
                        <a class="btn btn-sm btn-outline-secondary" href="${base}/mascotas?editar=${fila.id}">Editar</a>
                        <c:if test="${fila.activo}">
                            <pet:accion ruta="${base}/mascotas/desactivar" id="${fila.id}" texto="Desactivar"/>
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
