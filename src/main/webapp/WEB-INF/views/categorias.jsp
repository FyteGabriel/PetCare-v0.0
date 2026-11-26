<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<c:set var="titulo" value="Categorías"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <div class="col-lg-4">
        <pet:editor ruta="${base}/categorias" tituloNuevo="Nueva categoría" etiquetaNombre="Nombre"/>
    </div>
    <div class="col-lg-8">
        <pet:listado titulo="Consulta de categorías" columnas="Nombre,Estado,Acciones">
            <c:forEach items="${registros}" var="fila">
                <tr>
                    <td><c:out value="${fila.nombre}"/></td>
                    <td>${fila.activa ? 'Activa' : 'Inactiva'}</td>
                    <td class="text-nowrap">
                        <c:if test="${fila.activa}">
                            <a class="btn btn-sm btn-outline-secondary" href="${base}/categorias?editar=${fila.id}">Editar</a>
                            <pet:accion ruta="${base}/categorias/desactivar" id="${fila.id}" texto="Desactivar"/>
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
