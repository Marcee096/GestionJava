<%@page import="java.util.List"%>
<%@page import="modelos.Carrera"%>
<%@page import="modelos.Facultad"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Facultades</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container">
            <h1 class="my-4">Gestión de Facultades</h1>

            <a href="FacultadServlet?accion=nuevo" class="btn btn-primary mb-3">Nueva Facultad</a>

            <table class="table table-striped">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Facultad> facultades = (List<Facultad>) request.getAttribute("facultades");
                        if (facultades != null && !facultades.isEmpty()) {
                            for (Facultad f : facultades) {
                    %>
                        <tr>
                            <td><%= f.getIdfacultad() %></td>
                            <td><%= f.getNombre() %></td>
                            <td>
                                <a href="FacultadServlet?accion=editar&id=<%= f.getIdfacultad() %>" class="btn btn-warning btn-sm">Editar</a>
                                <a href="FacultadServlet?accion=eliminar&id=<%= f.getIdfacultad() %>" class="btn btn-danger btn-sm">Eliminar</a>
                                <a href="FacultadServlet?accion=verCarrerasPorFacultad&codigoFacu=<%= f.getIdfacultad() %>" class="btn btn-info btn-sm">Ver Carreras</a>
                                
                            </td>
                        </tr>
                    <%
                            }
                        } else {
                    %>
                        <tr>
                            <td colspan="4" class="text-center">No hay facultades registradas</td>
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

