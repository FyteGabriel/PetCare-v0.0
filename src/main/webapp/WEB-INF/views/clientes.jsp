<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<pet:pagina titulo="Clientes">
    <div class="row g-4">
        <div class="col-lg-4">
            <pet:editor ruta="${base}/clientes" tituloNuevo="Nuevo cliente" etiquetaNombre="Nombre completo">
                <div class="form-check mb-3">
                    <input class="form-check-input" id="vip" type="checkbox" name="vip" value="true"
                           ${registro.vip ? 'checked' : ''}>
                    <label class="form-check-label" for="vip">Cliente VIP</label>
                </div>
            </pet:editor>
        </div>
        <div class="col-lg-8">
            <pet:listado titulo="Consulta de clientes" columnas="Nombre,VIP,Acciones">
                <td><c:out value="${fila.nombre}"/></td>
                <td>${fila.vip ? 'Sí' : 'No'}</td>
                <td class="text-nowrap">
                    <a class="btn btn-sm btn-outline-secondary" href="${base}/clientes?editar=${fila.id}">Editar</a>
                    <pet:accion ruta="${base}/clientes/eliminar" id="${fila.id}" texto="Eliminar"/>
                </td>
            </pet:listado>
        </div>
    </div>
</pet:pagina>
