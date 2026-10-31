<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Contacto · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-4">Contacto</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <div class="row g-4">
                <section class="col-md-5">
                    <img
                        src="${pageContext.request.contextPath}/images/cuidado.svg" class="img-fluid d-block mb-3" alt="Ilustración de un perro y un gato acompañando los datos de contacto de PetCare." width="430" height="340">
                    <h2 class="h5">Datos de contacto</h2>
                    <p>
                        Teléfono: 999 999 999
                        <br>
                        Correo: contacto@petcare.com
                        <br>
                        Horario: lunes a domingo, 8:00 a 18:00
                    </p>
                    <a href="${pageContext.request.contextPath}/login">Ingresar al sistema</a>
                </section>
            </div>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
