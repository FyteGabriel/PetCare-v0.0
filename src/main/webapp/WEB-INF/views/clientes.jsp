<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Clientes"/>
<%@ include file="componentes/inicio.jspf" %>

<c:set var="editando" value="${not empty registro}"/>
<details class="mb-3" ${editando ? 'open' : ''}>
    <summary class="btn btn-primary">${editando ? 'Editar registro' : 'Nuevo cliente'}</summary>
    <form class="border rounded bg-white p-3 mt-2"
          action="${base}/clientes/${editando ? 'actualizar' : 'guardar'}" method="post">
        <c:if test="${editando}">
            <input type="hidden" name="id" value="${registro.id}">
        </c:if>

        <label class="form-label" for="nombre">Nombre completo</label>
        <input class="form-control mb-3" id="nombre" name="nombre"
               value="<c:out value="${registro.nombre}"/>" maxlength="120" required>

        <div class="form-check mb-3">
            <input class="form-check-input" id="vip" type="checkbox" name="vip" value="true"
                   ${registro.vip ? 'checked' : ''}>
            <label class="form-check-label" for="vip">Cliente VIP</label>
        </div>

        <button class="btn btn-primary" type="submit">Guardar</button>
        <c:if test="${editando}">
            <a class="btn btn-outline-secondary" href="${base}/clientes">Volver</a>
        </c:if>
    </form>
</details>

<div class="table-responsive">
    <table class="table table-sm table-striped align-middle">
        <thead>
            <tr>
                <th scope="col">Nombre</th>
                <th scope="col">VIP</th>
                <th scope="col">Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:if test="${empty registros}">
                <tr><td colspan="3">No hay registros.</td></tr>
            </c:if>
            <c:forEach items="${registros}" var="fila">
                <tr>
                    <td><c:out value="${fila.nombre}"/></td>
                    <td>${fila.vip ? 'Sí' : 'No'}</td>
                    <td class="text-nowrap">
                        <a class="btn btn-sm btn-outline-secondary" href="${base}/clientes?editar=${fila.id}">Editar</a>
                        <form class="d-inline" action="${base}/clientes/eliminar" method="post"
                              onsubmit="return confirm('¿Eliminar este registro?')">
                            <input type="hidden" name="id" value="${fila.id}">
                            <button class="btn btn-sm btn-outline-danger" type="submit">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="componentes/footer.jspf" %>
