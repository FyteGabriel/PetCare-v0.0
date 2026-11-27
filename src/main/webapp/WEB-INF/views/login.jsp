<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Login"/><%@ include file="componentes/cabecera.jspf" %>
<form action="${base}/login" method="post" class="bg-white p-4 rounded-3 shadow-sm" style="max-width:360px">
    <p>Usuario<br><input name="usuario" class="w-100 mt-1" required></p>
    <p>Contraseña<br><input name="clave" type="password" class="w-100 mt-1" required></p>
    <button>Ingresar</button>
</form>
<%@ include file="componentes/pie.jspf" %>
