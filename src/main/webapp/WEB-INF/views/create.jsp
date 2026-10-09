<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>PetCare - Registrar</title>
</head>
<body>
    <section id="registrar-cliente">
        <%-- Registrar Cliente --%>
    </section>

    <section id="registrar-mascota">
        <%-- Registrar Mascota --%>
    </section>

    <section id="registrar-categoria">
    <h2>Registrar categoría</h2>

    <form action="${pageContext.request.contextPath}/categorias/guardar" method="post">
        <label for="nombreCategoria">Nombre:</label>
        <input type="text" id="nombreCategoria" name="nombre" required>

        <label for="descripcionCategoria">Descripción:</label>
        <input type="text" id="descripcionCategoria" name="descripcion" required>

        <button type="submit">Guardar categoría</button>
    </form>
    </section>

<section id="registrar-servicio">
    <h2>Registrar Servicio</h2>
    <c:if test="${not empty mensaje}"><p>${mensaje}</p></c:if>
    <c:if test="${not empty error}"><p>${error}</p></c:if>
    <form action="${pageContext.request.contextPath}/servicios/guardar" method="post">
        Nombre: <input name="nombre" required>
        Precio: <input name="precio" required>
        Categoría:
        <select name="categoriaId">
            <c:forEach var="c" items="${categorias}">
                <c:if test="${c.activo}">
                    <option value="${c.id}">${c.nombre}</option>
                </c:if>
            </c:forEach>
        </select>
        <button>Guardar</button>
    </form>
</section>
    <section id="agendar-cita">
        <%-- Agendar Cita --%>
    </section>
</body>
</html>

