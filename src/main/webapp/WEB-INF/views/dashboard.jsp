<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
    <head>
        <title>Actividad · PetCare</title>
        <%@ include file="componentes/head.jsp" %>
    </head>
    <body>
        <%@ include file="componentes/header.jsp" %>
        <%@ include file="componentes/menu.jsp" %>
        <a class="visually-hidden-focusable" href="#contenido">Saltar al contenido</a>
        <main class="container py-4" id="contenido">
            <div class="d-flex flex-wrap justify-content-between gap-3 align-items-end">
                <div>
                    <p class="etiqueta-seccion">Consultorio / Dashboard</p>
                    <h1 class="h3 mb-1">Agenda y actividad</h1>
                    <p class="small text-secondary mb-0">Del ${desde} al ${hoy}. Los datos se consultan al abrir esta página.</p>
                </div>
                <form action="${pageContext.request.contextPath}/dashboard" method="get" class="d-flex gap-2 align-items-end">
                    <div>
                        <label class="form-label mb-1" for="periodo">Periodo de las gráficas</label>
                        <select class="form-select control-periodo" name="dias" id="periodo">
                            <option value="7" ${dias == 7 ? 'selected' : ''}>Últimos 7 días</option>
                            <option value="14" ${dias == 14 ? 'selected' : ''}>Últimos 14 días</option>
                            <option value="30" ${dias == 30 ? 'selected' : ''}>Últimos 30 días</option>
                        </select>
                    </div>
                    <button class="btn btn-primary" type="submit">Consultar</button>
                </form>
            </div>
            <%@ include file="componentes/mensajes.jsp" %>
            <c:if test="${modoPruebas}">
                <p class="aviso-pruebas mt-3 mb-0">
                    Base de práctica. Incluye cinco registros ficticios por módulo; los cambios que hagas también aparecen en las gráficas.
                </p>
            </c:if>
            <section aria-labelledby="titulo-hoy" class="resumen-dia">
                <h2 class="visually-hidden" id="titulo-hoy">Hoy ${hoy}</h2>
                <dl class="row g-3 mb-0">
                    <div class="col-6 col-lg">
                        <dt>Programadas para hoy</dt>
                        <dd>${programadasHoy}</dd>
                    </div>
                    <div class="col-6 col-lg">
                        <dt>Atendidas hoy</dt>
                        <dd>${atendidasHoy}</dd>
                    </div>
                    <div class="col-6 col-lg">
                        <dt>Canceladas hoy</dt>
                        <dd>${canceladasHoy}</dd>
                    </div>
                    <div class="col-6 col-lg">
                        <dt>Ingresos estimados hoy</dt>
                        <dd>S/ ${ingresosHoy}</dd>
                    </div>
                    <div class="col-6 col-lg">
                        <dt>Clientes activos</dt>
                        <dd>${clientesActivos}</dd>
                    </div>
                </dl>
            </section>
            <div class="row g-3 mb-3">
                <article class="col-lg-8">
                    <div class="panel">
                        <div class="d-flex justify-content-between gap-3">
                            <div>
                                <h2 class="panel-titulo">Registro de citas</h2>
                                <p class="panel-nota">Citas creadas cada día, incluidas las que luego se cancelaron.</p>
                            </div>
                            <div class="text-end">
                                <p class="dato-periodo">${totalRegistradas}</p>
                                <span class="periodo-etiqueta">en el periodo</span>
                            </div>
                        </div>
                        <div class="grafico grafico-principal">
                            <canvas
                                id="citas-registradas"
                                role="img"
                                aria-label="Citas registradas por día. Total del periodo: ${totalRegistradas}."
                            >
                                Consulta la tabla de datos al final.
                            </canvas>
                        </div>
                    </div>
                </article>
                <aside class="col-lg-4">
                    <div class="panel">
                        <div class="d-flex justify-content-between gap-2 align-items-center">
                            <h2 class="panel-titulo mb-0">Agenda pendiente</h2>
                            <a class="small" href="${pageContext.request.contextPath}/citas">Ver agenda</a>
                        </div>
                        <ul class="agenda-proxima">
                            <c:forEach items="${proximas}" var="cita">
                                <li>
                                    <div class="d-flex justify-content-between gap-2">
                                        <strong>
                                            <c:out value="${cita.mascota.nombre}"/>
                                        </strong>
                                        <span class="small">${cita.hora}</span>
                                    </div>
                                    <c:if test="${cita.fechaHora.isBefore(ahora)}">
                                        <small class="text-danger">Pendiente de resolver</small>
                                    </c:if>
                                    <small>
                                        ${cita.fecha} ·
                                        <c:out value="${cita.servicio.nombre}"/>
                                    </small>
                                    <small>
                                        <c:out value="${cita.mascota.cliente.nombre}"/>
                                        <c:out value="${cita.mascota.cliente.apellidos}"/>
                                    </small>
                                </li>
                            </c:forEach>
                        </ul>
                        <c:if test="${empty proximas}">
                            <p class="small text-secondary mt-3">No hay citas pendientes en la agenda.</p>
                        </c:if>
                        <p class="small text-secondary mb-0">
                            Se muestran hasta cinco citas pendientes, ordenadas por fecha y hora.
                        </p>
                    </div>
                </aside>
            </div>
            <section class="row g-3" aria-label="Atención, cancelaciones, ingresos y clientes">
                <article class="col-md-6">
                    <div class="panel">
                        <div class="d-flex justify-content-between gap-3">
                            <div>
                                <h2 class="panel-titulo">Atenciones realizadas</h2>
                                <p class="panel-nota">Según el día en que se registró el diagnóstico.</p>
                            </div>
                            <div class="text-end">
                                <p class="dato-periodo">${totalAtendidas}</p>
                                <span class="periodo-etiqueta">atenciones</span>
                            </div>
                        </div>
                        <div class="grafico">
                            <canvas
                                id="citas-atendidas"
                                role="img"
                                aria-label="Citas atendidas por día. Total: ${totalAtendidas}."
                            >
                                Consulta la tabla de datos.
                            </canvas>
                        </div>
                    </div>
                </article>
                <article class="col-md-6">
                    <div class="panel">
                        <div class="d-flex justify-content-between gap-3">
                            <div>
                                <h2 class="panel-titulo">Cancelaciones</h2>
                                <p class="panel-nota">Según el día en que se canceló la reserva.</p>
                            </div>
                            <div class="text-end">
                                <p class="dato-periodo">${totalCanceladas}</p>
                                <span class="periodo-etiqueta">cancelaciones</span>
                            </div>
                        </div>
                        <div class="grafico">
                            <canvas
                                id="citas-canceladas"
                                role="img"
                                aria-label="Citas canceladas por día. Total: ${totalCanceladas}."
                            >
                                Consulta la tabla de datos.
                            </canvas>
                        </div>
                    </div>
                </article>
                <article class="col-md-6">
                    <div class="panel">
                        <div class="d-flex justify-content-between gap-3">
                            <div>
                                <h2 class="panel-titulo">Ingresos de las atenciones</h2>
                                <p class="panel-nota">Monto acordado de las citas atendidas. No acredita cobros.</p>
                            </div>
                            <div class="text-end">
                                <p class="dato-periodo">S/ ${totalIngresos}</p>
                                <span class="periodo-etiqueta">estimado</span>
                            </div>
                        </div>
                        <div class="grafico">
                            <canvas
                                id="ingresos-diarios"
                                role="img"
                                aria-label="Ingresos estimados de citas atendidas por día, en soles."
                            >
                                Consulta la tabla de datos.
                            </canvas>
                        </div>
                    </div>
                </article>
                <article class="col-md-6">
                    <div class="panel">
                        <div class="d-flex justify-content-between gap-3">
                            <div>
                                <h2 class="panel-titulo">Clientes nuevos</h2>
                                <p class="panel-nota">Propietarios incorporados al registro del consultorio.</p>
                            </div>
                            <div class="text-end">
                                <p class="dato-periodo">${totalClientes}</p>
                                <span class="periodo-etiqueta">registros</span>
                            </div>
                        </div>
                        <div class="grafico">
                            <canvas
                                id="clientes-nuevos"
                                role="img"
                                aria-label="Clientes registrados por día. Total: ${totalClientes}."
                            >
                                Consulta la tabla de datos.
                            </canvas>
                        </div>
                    </div>
                </article>
            </section>
            <noscript>
                <p class="alert alert-secondary mt-3">
                    Para ver las gráficas activa JavaScript. La tabla siguiente contiene todos los valores.
                </p>
            </noscript>
            <details class="tabla-datos mt-4">
                <summary>Consultar los valores de las gráficas</summary>
                <div class="table-responsive mt-2">
                    <table class="table table-sm">
                        <caption>Movimientos del ${desde} al ${hoy}</caption>
                        <thead>
                            <tr>
                                <th scope="col">Fecha</th>
                                <th scope="col">Citas creadas</th>
                                <th scope="col">Atendidas</th>
                                <th scope="col">Canceladas</th>
                                <th scope="col">Ingresos S/</th>
                                <th scope="col">Clientes nuevos</th>
                            </tr>
                        </thead>
                        <tbody id="dashboard-series">
                            <c:forEach items="${serie}" var="dia">
                                <tr
                                    data-dia="${dia.fecha}"
                                    data-registradas="${dia.registradas}"
                                    data-atendidas="${dia.atendidas}"
                                    data-canceladas="${dia.canceladas}"
                                    data-ingresos="${dia.ingresos}"
                                    data-clientes="${dia.clientes}"
                                >
                                    <td>${dia.fecha}</td>
                                    <td>${dia.registradas}</td>
                                    <td>${dia.atendidas}</td>
                                    <td>${dia.canceladas}</td>
                                    <td>${dia.ingresos}</td>
                                    <td>${dia.clientes}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </details>
        </main>
        <%@ include file="componentes/footer.jsp" %>
        <script src="${pageContext.request.contextPath}/vendor/chartjs/chart.umd.min.js">
        </script>
        <script src="${pageContext.request.contextPath}/js/dashboard.js">
        </script>
    </body>
</html>
