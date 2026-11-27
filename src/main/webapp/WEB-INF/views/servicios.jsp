<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:set var="titulo" value="Servicios"/>
<%@ include file="componentes/inicio.jspf" %>

<c:set var="editando" value="${not empty registro}"/>

<h2 class="h4 mb-3">Gestión de Servicios</h2>

<!-- FORMULARIO -->
<h5>${editando ? 'Editar servicio' : 'Nuevo servicio'}</h5>

<form action="${base}/servicios/${editando ? 'actualizar' : 'guardar'}"
      method="post" class="mb-4">

    <c:if test="${editando}">
        <input type="hidden" name="id" value="${registro.id}">
    </c:if>

    <label>Nombre del servicio</label>
    <input class="form-control mb-2" name="nombre"
           value="<c:out value='${registro.nombre}'/>"
           maxlength="120" required>

    <label>Categoría</label>
    <select class="form-select mb-2" name="categoriaId" required>
        <option value="">Seleccionar categoría</option>
        <c:forEach items="${categorias}" var="opcion">
            <option value="${opcion.id}"
                <c:if test="${opcion.id == registro.categoria.id}">selected</c:if>>
                <c:out value="${opcion.nombre}"/>
            </option>
        </c:forEach>
    </select>

    <label>Precio (S/)</label>
    <input class="form-control mb-3" type="number"
           name="precio" min="0.01" step="0.01"
           value="${registro.precio}" required>

    <button class="btn btn-primary" type="submit">Guardar</button>

    <c:if test="${editando}">
        <a href="${base}/servicios" class="btn btn-secondary">Cancelar</a>
    </c:if>
</form>

<hr>

<!-- LISTA DE SERVICIOS -->
<h5>Servicios registrados</h5>

<table class="table table-striped table-bordered">
    <thead>
        <tr>
            <th>Nombre</th>
            <th>Categoría</th>
            <th>Precio</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${registros}" var="fila">
            <tr>
                <td><c:out value="${fila.nombre}"/></td>
                <td><c:out value="${fila.categoria.nombre}"/></td>
                <td>S/ ${fila.precio}</td>
                <td>${fila.activo ? 'Activo' : 'Inactivo'}</td>
                <td>
                    <a class="btn btn-sm btn-outline-secondary"
                       href="${base}/servicios?editar=${fila.id}">
                        Editar
                    </a>

                    <c:choose>
                        <c:when test="${fila.activo}">
                            <form action="${base}/servicios/desactivar"
                                  method="post" class="d-inline">
                                <button class="btn btn-sm btn-outline-danger"
                                        name="id" value="${fila.id}">
                                    Desactivar
                                </button>
                                </button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <form action="${base}/servicios/reactivar"
                                  method="post" class="d-inline">
                               <button class="btn btn-sm btn-outline-success"
                                       name="id" value="${fila.id}">
                                   Activar
                               </button>
                                </button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="componentes/footer.jspf" %>

