<%@ tag pageEncoding="UTF-8" body-content="scriptless" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="pet" tagdir="/WEB-INF/tags" %>
<%@ attribute name="titulo" required="true" %>
<c:set var="base" scope="request" value="${pageContext.request.contextPath}"/>
<!doctype html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><c:out value="${titulo}"/> · PetCare</title>
    <link rel="stylesheet" href="${base}/vendor/bootstrap/bootstrap.min.css">
</head>
<body>
<pet:menu/>
<main class="container-fluid py-3 ${titulo == 'Publicidad' ? 'px-0' : 'px-md-4'}" id="contenido">
    <h1 class="${titulo == 'Publicidad' ? 'visually-hidden' : 'h3 mb-3'}"><c:out value="${titulo}"/></h1>
    <%@ include file="/WEB-INF/views/componentes/mensajes.jspf" %>
    <jsp:doBody/>
</main>
</body>
</html>
