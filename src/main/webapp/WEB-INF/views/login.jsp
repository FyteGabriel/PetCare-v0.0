<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <title>Iniciar sesión · PetCare</title>
    <%@ include file="componentes/head.jsp" %>
</head>
<body class="bg-light">
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/menu.jsp" %>
<main class="container py-4">
    <h1 class="h3 mb-4">Iniciar sesión</h1>
    <%@ include file="componentes/mensajes.jsp" %>
    <div class="row justify-content-center">
        <div class="col-sm-8 col-md-6 col-lg-4">
            <form class="bg-white border rounded p-4" action="${pageContext.request.contextPath}/login" method="post">
                <label class="form-label" for="usuario">Usuario</label>
                <input class="form-control mb-3" id="usuario" name="usuario" autocomplete="username" required>
                <label class="form-label" for="clave">Contraseña</label>
                <input class="form-control mb-3" id="clave" name="clave" type="password" autocomplete="current-password" required>
                <button class="btn btn-primary" type="submit">Ingresar</button>
            </form>
        </div>
    </div>
</main>
<%@ include file="componentes/footer.jsp" %>
</body>
</html>
