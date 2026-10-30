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
                        src="${pageContext.request.contextPath}/images/cuidado.svg"
                        class="img-fluid d-block mb-3"
                        alt="Ilustración de un perro y un gato acompañando los datos de contacto de PetCare."
                        width="430"
                        height="340"
                    >
                    <h2 class="h5">Datos de ejemplo</h2>
                    <p>
                        Teléfono: 999 999 999
                        <br>
                        Correo: contacto@petcare.com
                        <br>
                        Horario: lunes a domingo, 8:00 a 18:00
                    </p>
                    <a href="${pageContext.request.contextPath}/login">Ingresar al sistema</a>
                </section>
                <section class="col-md-7">
                    <h2 class="h5">Formulario de contacto</h2>
                    <p class="small text-secondary">Maqueta de demostración. No envía mensajes ni almacena datos.</p>
                    <form action="${pageContext.request.contextPath}/contacto" method="get" data-contact-demo>
                        <label class="form-label" for="contacto-nombre">Nombre</label>
                        <input class="form-control mb-3" id="contacto-nombre" name="nombre" required maxlength="120">
                        <label class="form-label" for="contacto-mensaje">Mensaje</label>
                        <textarea
                            class="form-control mb-3"
                            id="contacto-mensaje"
                            name="mensaje"
                            required
                            maxlength="500"
                            rows="3"
                        ></textarea>
                        <button class="btn btn-outline-secondary" type="submit">Probar formulario</button>
                        <p class="small mt-2" role="status" data-contact-status>
                        </p>
                    </form>
                </section>
            </div>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
