<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Login · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-4">Iniciar sesión</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <div class="row justify-content-center">
                <div class="col-md-6 col-lg-4 panel">
                    <p class="small text-secondary">
                        Accede como administrador o cliente para probar cada vista.
                    </p>
                    <form action="${pageContext.request.contextPath}/login" method="post">
                        <label class="form-label" for="login-usuario">Usuario</label>
                        <input
                            class="form-control mb-3"
                            type="text"
                            id="login-usuario"
                            name="usuario"
                            required
                            autocomplete="username"
                        >
                        <label class="form-label" for="login-clave">Contraseña</label>
                        <input
                            class="form-control mb-3"
                            type="password"
                            id="login-clave"
                            name="clave"
                            required
                            autocomplete="current-password"
                        >
                        <button class="btn btn-primary" type="submit">Ingresar</button>
                    </form>
                    <div class="small text-secondary mt-3">
                        <p class="mb-1">Administrador: <strong>admin / admin</strong></p>
                        <p>Cliente: <strong>cliente / cliente</strong></p>
                    </div>
                </div>
            </div>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
