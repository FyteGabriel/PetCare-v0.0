<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <title>Publicidad · PetCare</title>
    <%@ include file="componentes/head.jsp" %>
</head>
<body class="bg-light">
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/menu.jsp" %>
<main class="container py-4">
    <h1 class="h3 mb-4">Publicidad</h1>
    <%@ include file="componentes/mensajes.jsp" %>
    <img class="img-fluid rounded mb-4" src="${pageContext.request.contextPath}/images/publicidad.png"
         width="1672" height="941" alt="Cuidado y atención veterinaria PetCare">
    <h2 class="h5">Servicios de la veterinaria</h2>
    <div class="row row-cols-2 row-cols-md-5 g-2 mb-4">
        <div class="col"><div class="border bg-white rounded p-3 h-100">Consulta general</div></div>
        <div class="col"><div class="border bg-white rounded p-3 h-100">Vacunación</div></div>
        <div class="col"><div class="border bg-white rounded p-3 h-100">Desparasitación</div></div>
        <div class="col"><div class="border bg-white rounded p-3 h-100">Cirugía menor</div></div>
        <div class="col"><div class="border bg-white rounded p-3 h-100">Control preventivo</div></div>
    </div>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/login">Ingresar</a>
    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/contacto">Ver contacto</a>
</main>
<%@ include file="componentes/footer.jsp" %>
</body>
</html>
