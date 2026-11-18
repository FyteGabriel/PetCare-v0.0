<%@ tag pageEncoding="UTF-8" %>
<%@ attribute name="titulo" required="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><c:out value="${titulo}"/> · PetCare</title>
    <link rel="stylesheet" href="<c:url value='/vendor/bootstrap/bootstrap.min.css'/>">
</head>
<body class="bg-light">
<%@ include file="/WEB-INF/views/componentes/menu.jspf" %>
<main class="container py-4" id="contenido">
    <h1 class="h3 mb-3"><c:out value="${titulo}"/></h1>
    <%@ include file="/WEB-INF/views/componentes/mensajes.jspf" %>
    <jsp:doBody/>
</main>
<%@ include file="/WEB-INF/views/componentes/footer.jspf" %>
</body>
</html>
