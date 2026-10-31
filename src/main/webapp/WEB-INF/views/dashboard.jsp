<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Dashboard · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <h1 class="h3">Dashboard</h1>
            <p class="text-secondary">Del ${desde} al ${hoy}</p>
            <%@ include file="componentes/mensajes.jsp" %>

            <form action="${pageContext.request.contextPath}/dashboard" method="get" class="d-flex flex-wrap align-items-center gap-2 mb-4">
                <label for="periodo">Periodo</label>
                <select class="form-select w-auto" id="periodo" name="dias">
                    <option value="7" ${dias == 7 ? 'selected' : ''}>7 días</option>
                    <option value="14" ${dias == 14 ? 'selected' : ''}>14 días</option>
                    <option value="30" ${dias == 30 ? 'selected' : ''}>30 días</option>
                </select>
                <button class="btn btn-primary" type="submit">Ver</button>
            </form>

            <div class="row g-3">
                <c:forEach items="${graficos}" var="grafico">
                    <section class="col-md-6">
                        <h2 class="h6">${grafico.value}</h2>
                        <div class="grafico">
                            <canvas data-campo="${grafico.key}" role="img" aria-label="${grafico.value}">
                                Consulta los valores en la tabla de datos.
                            </canvas>
                        </div>
                    </section>
                </c:forEach>
            </div>

            <p class="small text-secondary mt-3">Citas según su fecha programada y estado actual. Montos de atenciones, no de cobros.</p>
            <noscript><p class="mt-3">Activa JavaScript para ver los gráficos o consulta la tabla de datos.</p></noscript>
            <details class="mt-4">
                <summary>Ver tabla de datos</summary>
                <div class="table-responsive mt-2">
                    <table class="table table-sm">
                        <caption>Datos del ${desde} al ${hoy}</caption>
                        <thead>
                            <tr>
                                <th scope="col">Fecha</th>
                                <th scope="col">Citas</th>
                                <th scope="col">Atendidas</th>
                                <th scope="col">Canceladas</th>
                                <th scope="col">Monto S/</th>
                                <th scope="col">Pendientes</th>
                            </tr>
                        </thead>
                        <tbody id="dashboard-series">
                            <c:forEach items="${serie}" var="dia">
                                <tr data-dia="${dia.fecha}" data-registradas="${dia.registradas}"
                                    data-atendidas="${dia.atendidas}" data-canceladas="${dia.canceladas}"
                                    data-ingresos="${dia.ingresos}" data-programadas="${dia.programadas}">
                                    <td>${dia.fecha}</td>
                                    <td>${dia.registradas}</td>
                                    <td>${dia.atendidas}</td>
                                    <td>${dia.canceladas}</td>
                                    <td>${dia.ingresos}</td>
                                    <td>${dia.programadas}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </details>
        </main>
        <%@ include file="componentes/footer.jsp" %>
        <script src="${pageContext.request.contextPath}/vendor/chartjs/chart.umd.min.js"></script>
        <script src="${pageContext.request.contextPath}/js/dashboard.js"></script>
    </body>
</html>
