<%@page import="modelos.Docente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Docentes</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container">
            <h1 class="my-4">Gestión de Docentes</h1>
            <a href="DocenteServlet?accion=nuevo" class="btn btn-primary mb-3">Nuevo Docente</a>

            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Cargo</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
    <%
        List<Docente> docentes = (List<Docente>) request.getAttribute("docentes");
        if (docentes != null && !docentes.isEmpty()) {
            for (Docente docente : docentes) {
    %>
        <tr>
            <td><%= docente.getIddocente() %></td>
            <td><%= docente.getNombre() %></td>
            <td><%= docente.getCargo() %></td>
            <td>
                <a href="DocenteServlet?accion=editar&id=<%= docente.getIddocente() %>" class="btn btn-warning btn-sm">Editar</a>
                <a href="DocenteServlet?accion=eliminar&id=<%= docente.getIddocente() %>" class="btn btn-danger btn-sm" onclick="return confirm('¿Seguro que desea eliminar este docente?')">Eliminar</a>
            </td>
        </tr>
    <%
            }
        } else {
    %>
        <tr>
            <td colspan="4" class="text-center">No hay docentes registrados</td>
        </tr>
    <%
        }
    %>
                </tbody>
            </table>

            <a href="<%= request.getContextPath() %>/IndexServlet" class="btn btn-secondary mt-3">Volver al inicio</a>
        </div>
    </body>
</html>

