<%@ tag pageEncoding="UTF-8" body-content="scriptless" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="titulo" required="true" %>
<%@ attribute name="columnas" required="true" %>
<h2 class="h5">${titulo}</h2>
<c:if test="${empty requestScope.registros}"><p>No hay registros.</p></c:if>
<div class="table-responsive">
    <table class="table table-sm align-middle">
        <thead>
            <tr>
                <c:forTokens items="${columnas}" delims="," var="nombre">
                    <th scope="col">${nombre}</th>
                </c:forTokens>
            </tr>
        </thead>
        <tbody><jsp:doBody/></tbody>
    </table>
</div>
