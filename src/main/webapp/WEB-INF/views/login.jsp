<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Iniciar sesión"/>
<%@ include file="componentes/inicio.jspf" %>

<form class="col-md-6 mx-auto" action="${base}/login" method="post">
    <label for="usuario">Usuario</label>
    <input class="form-control mb-3" id="usuario" name="usuario" autocomplete="username" required>
    <label for="clave">Contraseña</label>
    <input class="form-control mb-3" id="clave" name="clave" type="password" autocomplete="current-password" required>
    <button class="btn btn-primary" type="submit">Ingresar</button>
</form>

<%@ include file="componentes/footer.jspf" %>
