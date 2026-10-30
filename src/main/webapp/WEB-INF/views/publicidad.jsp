<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Publicidad · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-4">Publicidad</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <a class="d-block mb-4" href="${pageContext.request.contextPath}/${sessionScope.rol == 'ADMIN' ? 'citas' : 'mi-cuenta'}" aria-label="Consultar citas en PetCare">
                <img
                    src="${pageContext.request.contextPath}/images/publicidad.png"
                    class="img-fluid w-100 rounded"
                    alt="PetCare: cuidamos a tu mejor amigo. Atención veterinaria, baño y servicios para mascotas."
                    width="1672"
                    height="941"
                    fetchpriority="high"
                >
            </a>
            <p class="text-secondary">Conoce los servicios principales de PetCare.</p>
            <div class="row g-3">
                <section class="col-md-4">
                    <h2 class="h5">Consulta general</h2>
                    <p>Evaluación y control de la salud de tu mascota.</p>
                </section>
                <section class="col-md-4">
                    <h2 class="h5">Vacunación</h2>
                    <p>Atención preventiva según las necesidades de cada mascota.</p>
                </section>
                <section class="col-md-4">
                    <h2 class="h5">Desparasitación</h2>
                    <p>Orientación y cuidado preventivo.</p>
                </section>
            </div>
            <a class="btn btn-outline-secondary mt-3" href="${pageContext.request.contextPath}/contacto">Ver contacto</a>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
