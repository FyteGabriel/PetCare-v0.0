<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <title>Resumen · PetCare</title>
    <%@ include file="componentes/head.jsp" %>
</head>
<body class="bg-light">
<%@ include file="componentes/menu.jsp" %>
<main class="container py-4" id="contenido">
    <h1 class="h3 mb-4">Resumen</h1>
    <section class="mb-4" aria-labelledby="resumen">
        <h2 class="h5" id="resumen">Resumen de hoy</h2>
        <dl class="row row-cols-2 row-cols-md-5 g-2 mb-0">
            <div class="col"><div class="bg-white border rounded p-3 h-100"><dt class="small fw-normal">Citas programadas</dt><dd class="fs-4 mb-0">${hoy.programadas}</dd></div></div>
            <div class="col"><div class="bg-white border rounded p-3 h-100"><dt class="small fw-normal">Citas atendidas</dt><dd class="fs-4 mb-0">${hoy.atendidas}</dd></div></div>
            <div class="col"><div class="bg-white border rounded p-3 h-100"><dt class="small fw-normal">Citas canceladas</dt><dd class="fs-4 mb-0">${hoy.canceladas}</dd></div></div>
            <div class="col"><div class="bg-white border rounded p-3 h-100"><dt class="small fw-normal">Monto atendido</dt><dd class="fs-4 mb-0">S/ ${hoy.monto}</dd></div></div>
            <div class="col"><div class="bg-white border rounded p-3 h-100"><dt class="small fw-normal">Clientes registrados</dt><dd class="fs-4 mb-0">${totalClientes}</dd></div></div>
        </dl>
    </section>
    <section class="bg-white border rounded p-3" aria-labelledby="actividad">
        <h2 class="h5" id="actividad">Últimos siete días</h2>
        <p class="small text-secondary">Las cifras se agrupan por fecha de cita. Los días sin actividad valen cero.</p>
        <label class="form-label" for="dashboard-metrica">Métrica</label>
        <select class="form-select petcare-metric" id="dashboard-metrica">
            <c:forEach items="${graficos}" var="grafico" varStatus="estado">
                <option value="${estado.count}"><c:out value="${grafico.value}"/></option>
            </c:forEach>
        </select>
        <canvas id="dashboard-grafico" width="600" height="265" class="w-100 h-auto"
                aria-labelledby="actividad dashboard-metrica" role="img"></canvas>
    </section>
    <details class="mt-4">
        <summary>Ver los valores de los gráficos</summary>
        <div class="table-responsive mt-2">
            <table class="table table-sm bg-white">
                <thead><tr>
                    <th scope="col">Fecha</th>
                    <c:forEach items="${graficos}" var="grafico"><th scope="col">${grafico.value}</th></c:forEach>
                </tr></thead>
                <tbody id="dashboard-series">
                    <c:forEach items="${dias}" var="dia">
                        <tr>
                            <th scope="row">${dia.fecha}</th>
                            <c:forEach items="${graficos}" var="grafico"><td>${dia[grafico.key]}</td></c:forEach>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </details>
</main>
<%@ include file="componentes/footer.jsp" %>
<script src="${pageContext.request.contextPath}/js/dashboard.js"></script>
</body>
</html>
