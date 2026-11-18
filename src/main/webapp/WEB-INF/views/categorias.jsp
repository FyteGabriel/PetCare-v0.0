<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Categorías">
    <pet:editor ruta="/categorias" nuevo="Nueva categoría" registro="${registro}"/>
    <pet:tabla columnas="Nombre|Acciones" vacia="${empty registros}">
        <c:forEach items="${registros}" var="fila">
            <tr>
                <td><c:out value="${fila.nombre}"/></td>
                <td class="text-nowrap">
                    <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/categorias?editar=${fila.id}">Editar</a>
                    <pet:accion ruta="/categorias/eliminar" id="${fila.id}" texto="Eliminar"
                                confirmacion="¿Eliminar este registro?"/>
                </td>
            </tr>
        </c:forEach>
    </pet:tabla>
</pet:pagina>
