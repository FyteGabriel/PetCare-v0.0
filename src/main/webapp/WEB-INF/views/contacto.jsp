<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Contacto"/><%@ include file="componentes/cabecera.jspf" %>
<p class="text-secondary">Ubicación: Huancayo, Perú. · Teléfono: 999 999 999 · Horario: 08:00 a 18:00.</p>
<form onsubmit="event.preventDefault(); this.reset();" class="bg-white p-4 rounded-3 shadow-sm" style="max-width:460px">
    <p>Nombre<br><input class="w-100 mt-1" required></p>
    <p>Correo<br><input type="email" class="w-100 mt-1" required></p>
    <p>Teléfono<br><input type="tel" class="w-100 mt-1" required></p>
    <p>Mensaje<br><textarea rows="2" class="w-100 mt-1" required></textarea></p>
    <button>Enviar consulta</button>
</form>
<%@ include file="componentes/pie.jspf" %>
