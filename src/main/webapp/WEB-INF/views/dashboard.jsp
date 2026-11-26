<%@ page pageEncoding="UTF-8" %><%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Dashboard"/><%@ include file="componentes/cabecera.jspf" %>
<h5>Resumen de hoy</h5>
<table class="table table-sm w-auto">
    <tr><th>Citas programadas</th><td>${hoy.programadas}</td></tr>
    <tr><th>Citas atendidas</th><td>${hoy.atendidas}</td></tr>
    <tr><th>Citas canceladas</th><td>${hoy.canceladas}</td></tr>
    <tr><th>Monto atendido</th><td>S/ ${hoy.monto}</td></tr>
    <tr><th>Clientes registrados</th><td>${totalClientes}</td></tr>
</table>
<h5>Últimos siete días</h5>
<table class="table table-sm">
    <thead>
        <tr>
            <th>Métrica</th>
            <c:forEach items="${dias}" var="dia"><th>${dia.etiqueta}</th></c:forEach>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${metricas}" var="metrica">
            <tr>
                <th>${metrica.value}</th>
                <c:forEach items="${dias}" var="dia"><td>${dia[metrica.key]}</td></c:forEach>
            </tr>
        </c:forEach>
    </tbody>
</table>
<%@ include file="componentes/pie.jspf" %>
