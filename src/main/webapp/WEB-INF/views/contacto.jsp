<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Contacto"/><%@ include file="componentes/cabecera.jspf" %>
<p>Ubicación: Huancayo, Perú. | Teléfono: 999 999 999 | Horario: 08:00 a 18:00.</p>
<form onsubmit="event.preventDefault(); document.getElementById('aviso').hidden = false;">
    <p>Nombre: <input required></p>
    <p>Correo: <input type="email" required></p>
    <p>Teléfono: <input type="tel" required></p>
    <p>Mensaje: <textarea rows="2" required></textarea></p>
    <button>Probar consulta</button>
    <p id="aviso" hidden>Demostración. El mensaje no se envió.</p>
</form>
<%@ include file="componentes/pie.jspf" %>
