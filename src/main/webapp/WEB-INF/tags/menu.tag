<%@ tag pageEncoding="UTF-8" body-content="scriptless" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="conSesion" value="${not empty sessionScope.usuario}"/>
<nav class="navbar" aria-label="Menú principal">
    <div class="container-fluid justify-content-start gap-2">
        <a class="navbar-brand" href="${base}/${conSesion ? 'dashboard' : 'login'}">PetCare</a>
        <div class="nav flex-wrap">
            <a class="nav-link px-2" href="${base}/publicidad">Publicidad</a>
            <a class="nav-link px-2" href="${base}/contacto">Contacto</a>
            <c:if test="${conSesion}">
                <a class="nav-link px-2" href="${base}/dashboard">Dashboard</a>
                <a class="nav-link px-2" href="${base}/categorias">Categorías</a>
                <a class="nav-link px-2" href="${base}/servicios">Servicios</a>
                <a class="nav-link px-2" href="${base}/clientes">Clientes</a>
                <a class="nav-link px-2" href="${base}/mascotas">Mascotas</a>
                <a class="nav-link px-2" href="${base}/citas">Citas</a>
                <a class="nav-link px-2" href="${base}/atencion">Atención</a>
            </c:if>
        </div>
        <c:choose>
            <c:when test="${conSesion}">
                <form class="ms-auto" action="${base}/logout" method="post">
                    <button class="btn btn-sm btn-outline-secondary" type="submit">Salir</button>
                </form>
            </c:when>
            <c:otherwise>
                <a class="btn btn-sm btn-outline-secondary ms-auto" href="${base}/login">Login</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>
