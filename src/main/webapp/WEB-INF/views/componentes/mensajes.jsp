<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:if test="${not empty mensaje}">
    <div class="alert alert-success py-2" role="status">
        <c:out value="${mensaje}"/>
    </div>
</c:if>

<c:if test="${not empty error}">
    <div class="alert alert-danger py-2" role="alert">
        <c:out value="${error}"/>
    </div>
</c:if>
