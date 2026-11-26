<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Login"/><%@ include file="componentes/cabecera.jspf" %>
<form action="${base}/login" method="post">
    <p>Usuario: <input name="usuario" required></p>
    <p>Contraseña: <input name="clave" type="password" required></p>
    <button>Ingresar</button>
</form>
<%@ include file="componentes/pie.jspf" %>
