<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Clientes"/>
<%@ include file="componentes/inicio.jspf" %>

<div class="row g-4">
    <div class="col-lg-4">
        <c:set var="editando" value="${not empty registro}"/>
        <h2 class="h5">${editando ? 'Editar registro' : 'Nuevo cliente'}</h2>
        <form class="mb-4"
              action="${base}/clientes/${editando ? 'actualizar' : 'guardar'}" method="post">
            <label for="nombre">Nombre completo</label>
            <input class="form-control mb-3" id="nombre" name="nombre"
                   value="<c:out value="${registro.nombre}"/>" maxlength="120" required>

            <div class="form-check mb-3">
                <input class="form-check-input" id="vip" type="checkbox" name="vip" value="true"
                       ${registro.vip ? 'checked' : ''}>
                <label class="form-check-label" for="vip">Cliente VIP</label>
            </div>

            <button class="btn btn-primary" type="submit">Guardar</button>
            <c:if test="${editando}">
                <input type="hidden" name="id" value="${registro.id}">
                <a class="btn btn-outline-secondary" href="${base}/clientes">Volver</a>
            </c:if>
        </form>
    </div>
    <div class="col-lg-8">
        <h2 class="h5">Consulta de clientes</h2>
        <c:if test="${empty registros}">
            <p>No hay registros.</p>
        </c:if>
        <div class="table-responsive">
            <table class="table table-sm align-middle">
                <thead>
                    <tr>
                        <th scope="col">Nombre</th>
                        <th scope="col">VIP</th>
                        <th scope="col">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${registros}" var="fila">
                        <tr>
                            <td><c:out value="${fila.nombre}"/></td>
                            <td>${fila.vip ? 'Sí' : 'No'}</td>
                            <td class="text-nowrap">
                                <a class="btn btn-sm btn-outline-secondary" href="${base}/clientes?editar=${fila.id}">Editar</a>
                                <form class="d-inline" action="${base}/clientes/eliminar" method="post"
                                      onsubmit="return confirm('¿Eliminar este registro?')">
                                    <button class="btn btn-sm btn-outline-secondary" name="id" value="${fila.id}">Eliminar</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%@ include file="componentes/footer.jspf" %>
