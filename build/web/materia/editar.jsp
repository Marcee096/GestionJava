
<%@page import="modelos.Materia"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Editar Materia</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="my-4">Editar Materia</h1>
        <% 
            Materia materia = (Materia) request.getAttribute("materia");
            if (materia != null) {
        %>
        <form action="MateriaServlet?accion=actualizar" method="post">
            <input type="hidden" name="id" value="<%= materia.getIdmateria() %>">
            
            <div class="mb-3">
                <label for="nombre" class="form-label">Nombre:</label>
                <input type="text" id="nombre" name="nombre" class="form-control" value="<%= materia.getNombre() %>" required>
            </div>
            
            <button type="submit" class="btn btn-primary">Actualizar</button>
        </form>
        <% } else { %>
            <p>Materia no encontrada.</p>
        <% } %>
    </div>
</body>
</html>
