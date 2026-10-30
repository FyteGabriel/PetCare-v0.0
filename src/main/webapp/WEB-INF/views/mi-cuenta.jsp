<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Mi cuenta · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <main class="container py-4" id="contenido">
            <h1 class="h3 mb-3">Mi cuenta</h1>
            <%@ include file="componentes/mensajes.jsp" %>
            <p class="text-secondary">Consulta tus mascotas, tus citas y los servicios del consultorio.</p>
            <c:choose>
                <c:when test="${not empty cliente}">
                    <p>Bienvenida, <strong><c:out value="${cliente.nombre}"/> <c:out value="${cliente.apellidos}"/></strong>.</p>
                </c:when>
                <c:otherwise>
                    <p class="alert alert-info">Todavía no hay un cliente de ejemplo asociado a esta cuenta.</p>
                </c:otherwise>
            </c:choose>
            <div class="row g-4">
                <section class="col-lg-4">
                    <div class="panel">
                        <h2 class="h5">Mis mascotas</h2>
                        <c:forEach var="mascota" items="${mascotas}">
                            <p class="border-bottom pb-2">
                                <strong><c:out value="${mascota.nombre}"/></strong><br>
                                <c:out value="${mascota.especie}"/> · <c:out value="${mascota.raza}"/>
                            </p>
                        </c:forEach>
                        <c:if test="${empty mascotas}"><p>No tienes mascotas registradas.</p></c:if>
                    </div>
                </section>
                <section class="col-lg-8">
                    <div class="panel">
                        <h2 class="h5">Mis citas</h2>
                        <div class="table-responsive">
                            <table class="table align-middle">
                                <thead><tr><th>Fecha y hora</th><th>Mascota</th><th>Servicio</th><th>Estado</th></tr></thead>
                                <tbody>
                                    <c:forEach var="cita" items="${citas}">
                                        <tr>
                                            <td><c:out value="${cita.fecha}"/> <c:out value="${cita.hora}"/></td>
                                            <td><c:out value="${cita.mascota.nombre}"/></td>
                                            <td><c:out value="${cita.servicio.nombre}"/></td>
                                            <td><c:out value="${cita.estado}"/></td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty citas}"><tr><td colspan="4">No tienes citas registradas.</td></tr></c:if>
                                </tbody>
                            </table>
                        </div>
                        <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/contacto">Contactar al consultorio</a>
                    </div>
                </section>
                <section class="col-12">
                    <div class="panel">
                        <h2 class="h5">Servicios disponibles</h2>
                        <div class="row g-3">
                            <c:forEach var="servicio" items="${servicios}">
                                <article class="col-md-4">
                                    <h3 class="h6"><c:out value="${servicio.nombre}"/></h3>
                                    <p class="mb-1"><c:out value="${servicio.descripcion}"/></p>
                                    <p class="text-secondary">S/ <c:out value="${servicio.precio}"/></p>
                                </article>
                            </c:forEach>
                        </div>
                        <c:if test="${empty servicios}"><p>No hay servicios disponibles.</p></c:if>
                    </div>
                </section>
            </div>
        </main>
        <%@ include file="componentes/footer.jsp" %>
    </body>
</html>
