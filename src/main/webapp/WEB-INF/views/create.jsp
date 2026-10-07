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
        <%-- Registrar Servicio --%>
    </section>

    <section id="agendar-cita">
        <%-- Agendar Cita --%>
    </section>
</body>
</html>

