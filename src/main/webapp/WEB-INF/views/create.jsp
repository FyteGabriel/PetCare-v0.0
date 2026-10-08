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
                <div style="margin-top: 20px; border: 1px solid #000; padding: 15px;">
            <h3>Agendar Nueva Cita Veterinaria (PetCare)</h3>
            
            <c:if test="${not empty error}">
                <p style="color:red;">${error}</p>
            </c:if>

            <form action="/citas/guardar" method="post">
                <p>
                    <label>Mascota:</label>
                    <select name="mascota.idMascota" required>
                        <c:forEach var="m" items="${mascotas}">
                            <option value="${m.idMascota}">${m.nombre}</option>
                        </c:forEach>
                    </select>
                </p>
                <p>
                    <label>Servicio:</label>
                    <select name="servicio.idServicio" required>
                        <c:forEach var="s" items="${servicios}">
                            <option value="${s.idServicio}">${s.nombre} - S/. ${s.precio}</option>
                        </c:forEach>
                    </select>
                </p>
                <p>
                    <label>Fecha y Hora:</label>
                    <input type="datetime-local" name="fechaInput" required>
                </p>
                <p>
                    <label>Motivo:</label>
                    <input type="text" name="motivo" required>
                </p>
                <button type="submit">Agendar Cita</button>
            </form>
        </div>

    </section>
</body>
</html>

