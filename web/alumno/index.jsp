
<%@page import="modelos.Alumno"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gestión de Alumnos</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container">
            <h1 class="my-4">Gestión de Alumnos</h1>
            <a href="AlumnoServlet?accion=nuevo" class="btn btn-primary mb-3">Nuevo Alumno</a>
            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Registro</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
    <%
        List<Alumno> alumnos = (List<Alumno>) request.getAttribute("alumnos");
        if (alumnos != null && !alumnos.isEmpty()) {
            for (Alumno alumno : alumnos) {
    %>
        <tr>
            <td><%= alumno.getIdalumno() %></td>
            <td><%= alumno.getNombre() %></td>
            <td><%= alumno.getRegistro() %></td>
            <td>
                <a href="AlumnoServlet?accion=editar&id=<%= alumno.getIdalumno() %>" class="btn btn-warning btn-sm">Editar</a>
                <a href="AlumnoServlet?accion=eliminar&id=<%= alumno.getIdalumno() %>" class="btn btn-danger btn-sm">Eliminar</a>
            </td>
        </tr>
    <%
            }
        } else {
    %>
        <tr>
            <td colspan="4" class="text-center">No hay alumnos registrados</td>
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
