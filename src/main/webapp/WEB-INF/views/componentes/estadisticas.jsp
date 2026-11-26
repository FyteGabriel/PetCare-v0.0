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
        <div class="row row-cols-1 row-cols-md-2 g-3">
            <c:forEach items="${metricas}" var="metrica">
                <figure class="col mb-0">
                    <figcaption>${metrica.value}</figcaption>
                    <svg viewBox="0 0 360 128" class="w-100" role="img" aria-label="${metrica.value}, últimos siete días">
                        <path d="M27 20 V99 H339" fill="none" stroke="#adb5bd"/>
                        <c:forEach items="${dias}" var="dia" varStatus="pos">
                            <c:set var="valor" value="${dia[metrica.key]}"/>
                            <c:set var="x" value="${28 + pos.index * 50}"/>
                            <c:set var="y" value="${98 - 71 * valor / maximos[metrica.key]}"/>
                            <circle cx="${x}" cy="${y}" r="4" fill="#126074">
                                <title>${dia.fecha}: ${valor}</title>
                            </circle>
                            <text x="${x}" y="${y - 8}" text-anchor="middle" font-size="11">${valor}</text>
                            <text x="${x}" y="118" text-anchor="middle" font-size="11">${dia.etiqueta}</text>
                        </c:forEach>
                    </svg>
                </figure>
            </c:forEach>
        </div>
    </section>
</div>
