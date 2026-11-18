<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titulo" value="Resumen"/>
<%@ include file="componentes/inicio.jspf" %>

<section class="mb-4" aria-labelledby="resumen">
    <h2 class="h5" id="resumen">Resumen de hoy</h2>
    <ul class="list-group">
        <li class="list-group-item">Citas programadas <strong>${hoy.programadas}</strong></li>
        <li class="list-group-item">Citas atendidas <strong>${hoy.atendidas}</strong></li>
        <li class="list-group-item">Citas canceladas <strong>${hoy.canceladas}</strong></li>
        <li class="list-group-item">Monto atendido <strong>S/ ${hoy.monto}</strong></li>
        <li class="list-group-item">Clientes registrados <strong>${totalClientes}</strong></li>
    </ul>
</section>
<section class="bg-white border rounded p-3" aria-labelledby="actividad">
    <h2 class="h5" id="actividad">Últimos siete días</h2>
    <p class="small text-secondary">Las cifras se agrupan por fecha de cita. Los días sin actividad valen cero.</p>
    <label class="form-label" for="dashboard-metrica">Métrica</label>
    <select class="form-select w-auto" id="dashboard-metrica">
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
            <thead>
                <tr>
                    <th scope="col">Fecha</th>
                    <c:forEach items="${graficos}" var="grafico">
                        <th scope="col"><c:out value="${grafico.value}"/></th>
                    </c:forEach>
                </tr>
            </thead>
            <tbody id="dashboard-series">
                <c:forEach items="${dias}" var="dia">
                    <tr>
                        <th scope="row">${dia.fecha}</th>
                        <c:forEach items="${graficos}" var="grafico">
                            <td>${dia[grafico.key]}</td>
                        </c:forEach>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</details>
<script src="${base}/js/dashboard.js"></script>

<%@ include file="componentes/footer.jspf" %>
