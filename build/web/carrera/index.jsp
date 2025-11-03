
<%@page import="modelos.Carrera"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Gestión de Carreras</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="my-4">Gestión de Carreras</h1>
        <a href="CarreraServlet?accion=nuevo" class="btn btn-primary mb-3">Nueva Carrera</a>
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
                    List<Carrera> carreras = (List<Carrera>) request.getAttribute("carreras");
                    if (carreras != null) {
                        for (Carrera carrera : carreras) {
                %>
                <tr>
                    <td><%= carrera.getIdcarrera() %></td>
                    <td><%= carrera.getNombre() %></td>
                    <td>
                        <a href="CarreraServlet?accion=editar&id=<%= carrera.getIdcarrera() %>" class="btn btn-warning btn-sm">Editar</a>
                        <a href="CarreraServlet?accion=eliminar&id=<%= carrera.getIdcarrera() %>" class="btn btn-danger btn-sm">Eliminar</a>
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
