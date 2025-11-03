
<%@page import="modelos.Carrera"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Editar Carrera</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="my-4">Editar Carrera</h1>
        <% 
            Carrera carrera = (Carrera) request.getAttribute("carrera");
            if (carrera != null) {
        %>
        <form action="CarreraServlet?accion=actualizar" method="post">
            <input type="hidden" name="id" value="<%= carrera.getIdcarrera() %>">
            
            <div class="mb-3">
                <label for="nombre" class="form-label">Nombre:</label>
                <input type="text" id="nombre" name="nombre" class="form-control" value="<%= carrera.getNombre() %>" required>
            </div>
            
            <button type="submit" class="btn btn-primary">Actualizar</button>
        </form>
            <a href="<%= request.getContextPath() %>/index.jsp" class="btn btn-secondary mt-3">Volver al inicio</a>

        <% } else { %>
            <p>Carrera no encontrada.</p>
        <% } %>
    </div>
</body>
</html>
