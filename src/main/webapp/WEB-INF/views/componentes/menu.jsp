<c:if test="${not empty sessionScope.rol}">
<%@ page pageEncoding="UTF-8" %>
<nav class="navbar navbar-expand-lg border-bottom bg-white" aria-label="Menú principal">
    <div class="container">
        <button
            class="navbar-toggler"
            type="button"
            data-bs-toggle="collapse"
            data-bs-target="#menuPrincipal"
            aria-controls="menuPrincipal"
            aria-expanded="false"
            aria-label="Abrir menú"
        >
            <span class="navbar-toggler-icon">
            </span>
        </button>
        <div class="collapse navbar-collapse" id="menuPrincipal">
            <ul class="navbar-nav gap-lg-2">
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/publicidad' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/publicidad"
                        ${paginaActiva == '/publicidad' ? 'aria-current="page"' : ''}
                    >
                        Publicidad
                    </a>
                </li>
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/contacto' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/contacto"
                        ${paginaActiva == '/contacto' ? 'aria-current="page"' : ''}
                    >
                        Contacto
                    </a>
                </li>
                <c:if test="${sessionScope.rol == 'ADMIN'}">
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/dashboard' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/dashboard"
                        ${paginaActiva == '/dashboard' ? 'aria-current="page"' : ''}
                    >
                        Dashboard
                    </a>
                </li>
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/categorias' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/categorias"
                        ${paginaActiva == '/categorias' ? 'aria-current="page"' : ''}
                    >
                        Categorías
                    </a>
                </li>
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/servicios' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/servicios"
                        ${paginaActiva == '/servicios' ? 'aria-current="page"' : ''}
                    >
                        Servicios
                    </a>
                </li>
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/clientes' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/clientes"
                        ${paginaActiva == '/clientes' ? 'aria-current="page"' : ''}
                    >
                        Clientes
                    </a>
                </li>
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/mascotas' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/mascotas"
                        ${paginaActiva == '/mascotas' ? 'aria-current="page"' : ''}
                    >
                        Mascotas
                    </a>
                </li>
                <li class="nav-item">
                    <a
                        class="nav-link ${paginaActiva == '/citas' ? 'active fw-semibold' : ''}"
                        href="${pageContext.request.contextPath}/citas"
                        ${paginaActiva == '/citas' ? 'aria-current="page"' : ''}
                    >
                        Citas
                    </a>
                </li>
                </c:if>
                <c:if test="${sessionScope.rol == 'CLIENTE'}">
                    <li class="nav-item">
                        <a class="nav-link ${paginaActiva == '/mi-cuenta' ? 'active fw-semibold' : ''}"
                           href="${pageContext.request.contextPath}/mi-cuenta">Mi cuenta</a>
                    </li>
                </c:if>
            </ul>
        </div>
    </div>
</nav>

</c:if>
