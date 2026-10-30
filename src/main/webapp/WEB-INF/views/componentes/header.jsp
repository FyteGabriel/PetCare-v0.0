<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header class="border-bottom bg-white">
    <div class="container py-3 d-flex justify-content-between align-items-center gap-3">
        <a class="fw-semibold text-dark text-decoration-none fs-5" href="${pageContext.request.contextPath}/">
            PetCare
            <span class="small fw-normal text-secondary ms-2">Consultorio veterinario</span>
        </a>
        <c:choose>
            <c:when test="${not empty sessionScope.usuario}">
                <form action="${pageContext.request.contextPath}/logout" method="post">
                    <span class="small text-secondary me-2"><c:out value="${sessionScope.usuario}"/></span>
                    <button class="btn btn-sm btn-outline-secondary" type="submit">Cerrar sesión</button>
                </form>
            </c:when>
            <c:otherwise>
                <a class="btn btn-sm btn-outline-secondary" href="${pageContext.request.contextPath}/login">Ingresar</a>
            </c:otherwise>
        </c:choose>
    </div>
</header>
