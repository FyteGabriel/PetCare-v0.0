<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>PetCare - Listar</title>
</head>
<body>
    <section id="listar-clientes">
        <%-- Listar Clientes --%>
    </section>

    <section id="listar-mascotas">
        <%-- Listar Mascotas --%>
    </section>

    <section id="listar-categorias">
    <h2>Categorías</h2>

    <table>
        <thead>
            <tr>
                <th>Nombre</th>
                <th>Descripción</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty categorias}">
                    <tr>
                        <td colspan="4">No hay categorías registradas.</td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach items="${categorias}" var="categoria">
                        <tr>
                            <td><c:out value="${categoria.nombre}" /></td>
                            <td><c:out value="${categoria.descripcion}" /></td>
                            <td>${categoria.activo ? 'Activa' : 'Inactiva'}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/update?categoriaId=${categoria.id}">Editar</a>
                                <a href="${pageContext.request.contextPath}/delete?categoriaId=${categoria.id}">Desactivar</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
    </section>

   <section id="servicios">
       <h2>Servicios</h2>
       <table>
           <thead>
               <tr>
                   <th>Nombre</th>
                   <th>Precio</th>
                   <th>Categoría</th>
                   <th>Acciones</th>
               </tr>
           </thead>
           <c:forEach var="s" items="${servicios}">           <%-- una fila por servicio --%>
               <c:if test="${s.activo}">                      <%-- oculta los desactivados --%>
                   <tr>
                       <td>${s.nombre}</td>
                       <td>${s.precio}</td>
                       <td>${s.categoria.nombre}</td>
                       <td>
                           <a href="${pageContext.request.contextPath}/update?servicioId=${s.id}">Editar</a>
                           <a href="${pageContext.request.contextPath}/delete?servicioId=${s.id}">Desactivar</a>
                       </td>
                   </tr>
               </c:if>
           </c:forEach>
       </table>
   </section>

    <section id="listar-citas">
        <%-- Listar Citas --%>
    </section>
</body>
</html>

