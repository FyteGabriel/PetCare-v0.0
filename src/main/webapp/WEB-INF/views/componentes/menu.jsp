<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<header class="petcare-bar">
    <div class="container petcare-bar-inner">
        <c:choose>
            <c:when test="${not empty sessionScope.usuario}"><c:url value="/dashboard" var="inicioMenu"/></c:when>
            <c:otherwise><c:url value="/login" var="inicioMenu"/></c:otherwise>
        </c:choose>
        <a class="petcare-brand" href="${inicioMenu}">PetCare</a>
        <nav class="petcare-links" aria-label="Menú principal">
            <c:forTokens items="dashboard:Resumen,citas:Citas,clientes:Clientes,mascotas:Mascotas,servicios:Servicios,categorias:Categorías,publicidad:Publicidad,contacto:Contacto" delims="," var="opcionMenu">
                <c:set var="datosMenu" value="${fn:split(opcionMenu, ':')}"/>
                <c:if test="${not empty sessionScope.usuario or datosMenu[0] == 'publicidad' or datosMenu[0] == 'contacto'}">
                    <c:url value="/${datosMenu[0]}" var="urlMenu"/>
                    <c:set var="rutaActual" value="${empty requestScope['jakarta.servlet.forward.request_uri'] ? pageContext.request.requestURI : requestScope['jakarta.servlet.forward.request_uri']}"/>
                    <c:set var="rutaMenu" value="${pageContext.request.contextPath}/${datosMenu[0]}"/>
                    <c:set var="seleccionMenu" value="${rutaActual == rutaMenu}"/>
                    <a href="${urlMenu}" class="${seleccionMenu ? 'actual' : ''}" <c:if test="${seleccionMenu}">aria-current="page"</c:if>>${datosMenu[1]}</a>
                </c:if>
            </c:forTokens>
        </nav>
        <c:choose>
            <c:when test="${not empty sessionScope.usuario}">
                <form class="petcare-session" action="<c:url value='/logout'/>" method="post">
                    <button class="btn btn-sm btn-outline-secondary" type="submit">Salir</button>
                </form>
            </c:when>
            <c:otherwise>
                <a class="btn btn-sm btn-outline-secondary petcare-session" href="<c:url value='/login'/>">Ingresar</a>
            </c:otherwise>
        </c:choose>
    </div>
</header>
