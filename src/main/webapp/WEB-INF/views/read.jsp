<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>PetCare - Listar</title>
</head>
<body>
    <section id="listar-clientes">
        <%-- Listar Clientes --%>
    </section>

    <section id="listar-mascotas">
        <%-- Listar Mascotas --%>
    </section>

    <section id="listar-categorias">
        <%-- Listar Categorías --%>
    </section>

    <section id="listar-servicios">
        <%-- Listar Servicios --%>
    </section>

    <section id="listar-citas">
                <div style="margin-top: 20px;">
            <h3>Listado General de Citas Programadas</h3>
            <table border="1" cellpadding="5" cellspacing="0" style="width: 100%; text-align: left;">
                <thead>
                    <tr style="background-color: #f2f2f2;">
                        <th>ID</th>
                        <th>Fecha y Hora</th>
                        <th>Mascota</th>
                        <th>Servicio</th>
                        <th>Monto Final</th>
                        <th>Estado</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="c" items="${citas}">
                        <tr>
                            <td>${c.idCita}</td>
                            <td>${c.fechaHora}</td>
                            <td>${c.mascota.nombre}</td>
                            <td>${c.servicio.nombre}</td>
                            <td><strong>S/. ${c.montoFinal}</strong> (Desc: ${c.descuentoPct}%)</td>
                            <td>${c.estado}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

    </section>
</body>
</html>

