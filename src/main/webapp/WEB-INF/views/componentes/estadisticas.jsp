<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h5>Resumen de hoy</h5>
<table class="table table-sm w-auto mb-4 shadow-sm">
    <tr><th>Citas programadas</th><td>${hoy.programadas}</td><th>Citas atendidas</th><td>${hoy.atendidas}</td><th>Citas canceladas</th><td>${hoy.canceladas}</td><th>Monto atendido</th><td>S/ ${hoy.monto}</td><th>Clientes</th><td>${totalClientes}</td></tr>
</table>
<h5>Últimos siete días</h5>
<div class="row row-cols-1 row-cols-md-2 g-3">
    <c:forEach items="${graficos}" var="g">
        <div class="col">
            <div class="bg-white p-3 rounded-3 shadow-sm">
                <small><b>${g.titulo}</b></small>
                <svg viewBox="0 0 360 128" class="w-100">
                    <path d="M27 20 V99 H339" fill="none" stroke="#adb5bd"/>
                    <polyline fill="none" stroke="#126074" stroke-width="2" points="${g.linea}"/>
                    <c:forEach items="${g.puntos}" var="p">
                        <circle cx="${p.x}" cy="${p.y}" r="4" fill="#126074"/>
                        <text x="${p.x}" y="${p.y - 8}" text-anchor="middle" font-size="11">${p.valor}</text>
                        <text x="${p.x}" y="118" text-anchor="middle" font-size="11">${p.etiqueta}</text>
                    </c:forEach>
                </svg>
            </div>
        </div>
    </c:forEach>
</div>
