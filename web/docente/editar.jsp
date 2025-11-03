<%@page import="modelos.Docente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Editar Docente</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="my-4">Editar Docente</h1>
        <% 
            Docente docente = (Docente) request.getAttribute("docente");
            if (docente != null) {
        %>
        <form action="DocenteServlet?accion=actualizar" method="post">
            <input type="hidden" name="id" value="<%= docente.getIddocente() %>">
            
            <div class="mb-3">
                <label for="nombre" class="form-label">Nombre:</label>
                <input type="text" id="nombre" name="nombre" class="form-control" value="<%= docente.getNombre() %>" required>
            </div>

            <div class="mb-3">
                <label for="cargo" class="form-label">Cargo:</label>
                <input type="text" id="cargo" name="cargo" class="form-control" value="<%= docente.getCargo() %>" required>
            </div>

            <button type="submit" class="btn btn-primary">Actualizar</button>
            <a href="DocenteServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
        </form>
        <% } else { %>
            <p>Docente no encontrado.</p>
        <% } %>
    </div>
</body>
</html>

