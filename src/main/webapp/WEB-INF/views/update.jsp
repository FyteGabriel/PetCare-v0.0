<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>PetCare - Actualizar</title>
</head>
<body>
    <section id="editar-cliente">
        <%-- Editar Cliente --%>
    </section>

    <section id="editar-mascota">
        <%-- Editar Mascota --%>
    </section>

    <section id="editar-categoria">
    <h2>Editar categoría</h2>

    <c:choose>
        <c:when test="${not empty categoriaEditar}">
            <form action="${pageContext.request.contextPath}/categorias/actualizar" method="post">
                <input type="hidden" name="id" value="${categoriaEditar.id}">

                <label for="nombreCategoria">Nombre:</label>
                <input type="text" id="nombreCategoria" name="nombre"
                       value="<c:out value='${categoriaEditar.nombre}' />" required>

                <label for="descripcionCategoria">Descripción:</label>
                <input type="text" id="descripcionCategoria" name="descripcion"
                       value="<c:out value='${categoriaEditar.descripcion}' />" required>

                <button type="submit">Guardar cambios</button>
            </form>
        </c:when>
        <c:otherwise>
            <p>Selecciona una categoría desde <a href="${pageContext.request.contextPath}/read">la lista de categorías</a> para editarla.</p>
        </c:otherwise>
    </c:choose>
</section>

    <section id="editar-servicio">
        <h2>Editar Servicio</h2>
        <c:if test="${not empty servicioEditar}">              <%-- solo si eligió un servicio --%>
            <form action="${pageContext.request.contextPath}/servicios/actualizar" method="post">
                <input type="hidden" name="id" value="${servicioEditar.id}">
                <input type="hidden" name="categoriaId" value="${servicioEditar.categoria.id}">
                Nombre: <input name="nombre" value="${servicioEditar.nombre}" required>
                Precio: <input name="precio" value="${servicioEditar.precio}" required>
                <button>Actualizar</button>
            </form>
        </c:if>
    </section>

    <section id="atender-cita">
        <%-- Atender Cita --%>
    </section>
</body>
</html>

