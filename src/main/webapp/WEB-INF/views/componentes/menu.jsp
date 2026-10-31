<%@ page pageEncoding="UTF-8" %>
<c:if test="${not empty sessionScope.rol}">
    <nav class="navbar navbar-expand-lg border-bottom bg-white" aria-label="Menú principal">
        <div class="container">
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menuPrincipal"
                    aria-controls="menuPrincipal" aria-expanded="false" aria-label="Abrir menú">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="menuPrincipal">
                <ul class="navbar-nav gap-lg-2">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/publicidad">Publicidad</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/contacto">Contacto</a>
                    </li>
                    <c:if test="${sessionScope.rol == 'ADMIN'}">
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/categorias">Categorías</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/servicios">Servicios</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/clientes">Clientes</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/mascotas">Mascotas</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/citas">Citas</a>
                        </li>
                    </c:if>
                    <c:if test="${sessionScope.rol == 'CLIENTE'}">
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/mi-cuenta">Mi cuenta</a>
                        </li>
                    </c:if>
                </ul>
            </div>
        </div>
    </nav>
</c:if>
