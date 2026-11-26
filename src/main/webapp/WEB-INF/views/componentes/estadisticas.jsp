<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="row g-4">
    <section class="col-xl-3">
        <h2 class="h5">Resumen de hoy</h2>
        <table class="table table-sm">
            <tbody>
                <tr><th scope="row">Citas programadas</th><td>${hoy.programadas}</td></tr>
                <tr><th scope="row">Citas atendidas</th><td>${hoy.atendidas}</td></tr>
                <tr><th scope="row">Citas canceladas</th><td>${hoy.canceladas}</td></tr>
                <tr><th scope="row">Monto atendido</th><td>S/ ${hoy.monto}</td></tr>
                <tr><th scope="row">Clientes registrados</th><td>${totalClientes}</td></tr>
            </tbody>
        </table>
    </section>
    <section class="col-xl-9">
        <h2 class="h5">Últimos siete días</h2>
        <div class="table-responsive">
            <table class="table table-sm">
                <thead>
                    <tr>
                        <th scope="col">Fecha</th>
                        <c:forEach items="${metricas}" var="metrica">
                            <th scope="col"><c:out value="${metrica.value}"/></th>
                        </c:forEach>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${dias}" var="dia">
                        <tr>
                            <th scope="row">${dia.fecha}</th>
                            <c:forEach items="${metricas}" var="metrica">
                                <td>${dia[metrica.key]}</td>
                            </c:forEach>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </section>
</div>
