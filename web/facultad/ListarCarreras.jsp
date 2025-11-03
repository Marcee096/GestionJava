<%@page import="java.util.List"%>
<%@page import="modelos.Carrera"%>
<%@page import="modelos.Facultad"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Carreras de la Facultad</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-4">

    <h2 class="mb-4 text-center">
        Carreras de la Facultad: 
        <%= ((Facultad) request.getAttribute("facultad")).getNombre() %>
    </h2>

    <table class="table table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Nombre</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Carrera> carreras = (List<Carrera>) request.getAttribute("carreras");
                if (carreras != null && !carreras.isEmpty()) {
                    for (Carrera c : carreras) {
            %>
                        <tr>
                            <td><%= c.getIdcarrera() %></td>
                            <td><%= c.getNombre() %></td>
                        </tr>
            <%
                    }
                } else {
            %>
                    <tr><td colspan="2" class="text-center">No hay carreras disponibles.</td></tr>
            <%
                }
            %>
        </tbody>
    </table>

    <div class="text-center">
        <a href="<%= request.getContextPath() %>/FacultadServlet?accion=listar" class="btn btn-secondary">Volver</a>
    </div>

</body>
</html>

