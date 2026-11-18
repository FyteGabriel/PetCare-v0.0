<%@ tag pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ attribute name="columnas" required="true" %>
<%@ attribute name="vacia" required="true" type="java.lang.Boolean" %>
<%@ attribute name="mensajeVacio" %>

<c:set var="titulos" value="${fn:split(columnas, '|')}"/>
<div class="table-responsive rounded border bg-white">
    <table class="table table-sm table-striped align-middle mb-0">
        <thead class="table-light">
            <tr>
                <c:forEach items="${titulos}" var="columna">
                    <th scope="col"><c:out value="${columna}"/></th>
                </c:forEach>
            </tr>
        </thead>
        <tbody>
            <c:if test="${vacia}">
                <tr>
                    <td colspan="${fn:length(titulos)}"><c:out value="${mensajeVacio}" default="No hay registros."/></td>
                </tr>
            </c:if>
            <jsp:doBody/>
        </tbody>
    </table>
</div>
