<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Categorías"/>
<%@ include file="componentes/inicio.jspf" %>

<c:set var="editando" value="${not empty registro}"/>
<h2 class="h5">${editando ? 'Editar registro' : 'Nueva categoría'}</h2>
<form class="mb-4"
      action="${base}/categorias/${editando ? 'actualizar' : 'guardar'}" method="post">
    <label for="nombre">Nombre</label>
    <input class="form-control mb-3" id="nombre" name="nombre"
           value="<c:out value="${registro.nombre}"/>" maxlength="120" required>

    <button class="btn btn-primary" type="submit">Guardar</button>
    <c:if test="${editando}">
        <input type="hidden" name="id" value="${registro.id}">
        <a class="btn btn-outline-secondary" href="${base}/categorias">Volver</a>
    </c:if>
</form>

<c:if test="${empty registros}">
    <p>No hay registros.</p>
</c:if>
<div class="table-responsive">
    <table class="table table-striped">
        <thead>
            <tr>
                <th scope="col">Nombre</th>
                <th scope="col">Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${registros}" var="fila">
                <tr>
                    <td><c:out value="${fila.nombre}"/></td>
                    <td class="text-nowrap">
                        <a class="btn btn-sm btn-outline-secondary" href="${base}/categorias?editar=${fila.id}">Editar</a>
                        <form class="d-inline" action="${base}/categorias/eliminar" method="post"
                              onsubmit="return confirm('¿Eliminar este registro?')">
                            <button class="btn btn-sm btn-outline-danger" name="id" value="${fila.id}">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="componentes/footer.jspf" %>
