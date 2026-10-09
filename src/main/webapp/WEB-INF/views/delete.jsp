<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>PetCare - Desactivar</title>
</head>
<body>
    <section id="desactivar-cliente">
        <%-- Desactivar Cliente --%>
    </section>

    <section id="desactivar-mascota">
        <%-- Desactivar Mascota --%>
    </section>

    <section id="desactivar-categoria">
    <h2>Desactivar categoría</h2>

    <c:choose>
        <c:when test="${not empty categoriaEliminar}">
            <p>¿Deseas desactivar la categoría
                <strong><c:out value="${categoriaEliminar.nombre}" /></strong>?
            </p>

            <form action="${pageContext.request.contextPath}/categorias/desactivar" method="post">
                <input type="hidden" name="id" value="${categoriaEliminar.id}">
                <button type="submit">Sí, desactivar</button>
            </form>
        </c:when>
        <c:otherwise>
            <p>Selecciona una categoría desde
                <a href="${pageContext.request.contextPath}/read">la lista de categorías</a>
                para desactivarla.
            </p>
        </c:otherwise>
    </c:choose>
</section>

   <section id="desactivar-servicio">
       <h2>Desactivar Servicio</h2>
       <c:if test="${not empty servicioEliminar}">
           <p>¿Deseas desactivar <b>${servicioEliminar.nombre}</b>?</p>
           <form action="${pageContext.request.contextPath}/servicios/desactivar" method="post">
               <input type="hidden" name="id" value="${servicioEliminar.id}">
               <button>Sí, desactivar</button>
               <a href="${pageContext.request.contextPath}/read">Cancelar</a>
           </form>
       </c:if>
   </section>

    <section id="cancelar-cita">
        <%-- Cancelar Cita --%>
    </section>
</body>
</html>

