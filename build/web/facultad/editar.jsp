<%@page import="modelos.Facultad"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Editar Facultad</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="my-4">Editar Facultad</h1>
        <%
            Facultad facultad = (Facultad) request.getAttribute("facultad");
            if (facultad != null) {
        %>
        <form action="FacultadServlet?accion=actualizar" method="post">
            <input type="hidden" name="id" value="<%= facultad.getIdfacultad() %>">

            <div class="mb-3">
                <label for="nombre" class="form-label">Nombre:</label>
                <input type="text" id="nombre" name="nombre" class="form-control" 
                       value="<%= facultad.getNombre() %>" required>
            </div>

            <button type="submit" class="btn btn-primary">Actualizar</button>
            <a href="FacultadServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
        </form>
        <% } else { %>
            <div class="alert alert-danger mt-3">Facultad no encontrada.</div>
        <% } %>
    </div>
</body>
</html>

