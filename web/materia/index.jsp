
<%@page import="modelos.Materia"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Materias</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="my-4">Gestión de Materias</h1>
        <a href="MateriaServlet?accion=nuevo" class="btn btn-primary mb-3">Nueva Materia</a>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Materia> materias = (List<Materia>) request.getAttribute("materias");
                    if (materias != null) {
                        for (Materia materia : materias) {
                %>
                <tr>
                    <td><%= materia.getIdmateria() %></td>
                    <td><%= materia.getNombre() %></td>
                    <td>
                        <a href="MateriaServlet?accion=editar&id=<%= materia.getIdmateria() %>" class="btn btn-warning btn-sm">Editar</a>
                        <a href="MateriaServlet?accion=eliminar&id=<%= materia.getIdmateria() %>" class="btn btn-danger btn-sm">Eliminar</a>
                    </td>
                </tr>
                <% 
                        }
                    } 
                %>
            </tbody>
        </table>
            <a href="<%= request.getContextPath() %>/IndexServlet" class="btn btn-secondary mt-3">Volver al inicio</a>
    </div>
</body>
</html>
