<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<pet:pagina titulo="Iniciar sesión">
    <form class="card card-body col-sm-8 col-md-6 col-lg-4 mx-auto" action="${pageContext.request.contextPath}/login" method="post">
        <label class="form-label" for="usuario">Usuario</label>
        <input class="form-control mb-3" id="usuario" name="usuario" autocomplete="username" required>
        <label class="form-label" for="clave">Contraseña</label>
        <input class="form-control mb-3" id="clave" name="clave" type="password" autocomplete="current-password" required>
        <button class="btn btn-primary" type="submit">Ingresar</button>
    </form>
</pet:pagina>
