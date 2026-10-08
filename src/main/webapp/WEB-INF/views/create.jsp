<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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
        <form action="${pageContext.request.contextPath}/servicios/guardar" method="post">
            <label>Nombre:</label>
            <input type="text" name="nombre" required><br>

            <label>Descripción:</label>
            <input type="text" name="descripcion"><br>

            <label>Precio:</label>
            <input type="number" step="0.01" name="precio" required><br>

            <label>ID de categoría:</label>
            <input type="number" name="categoria.id" required><br>

            <button type="submit">Guardar servicio</button>
        </form>
    </section>

    <section id="agendar-cita">
        <%-- Agendar Cita --%>
    </section>
</body>
</html>

