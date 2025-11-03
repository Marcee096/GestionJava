<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Nueva Carrera</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h1 class="mb-4">Registrar Nueva Carrera</h1>

        <form action="CarreraServlet?accion=guardar" method="post" class="border p-4 rounded shadow-sm">
            <div class="mb-3">
                <label class="form-label">Nombre:</label>
                <input type="text" name="nombre" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Facultad:</label>
                <select name="facultad_idfacultad" class="form-select" required>
                    <option value="">Seleccione una facultad</option>
                    <c:forEach var="facultad" items="${facultades}">
                        <option value="${facultad.idfacultad}">${facultad.nombre}</option>
                    </c:forEach>
                </select>
            </div>

            <button type="submit" class="btn btn-primary">Guardar</button>
            <a href="CarreraServlet?accion=listar" class="btn btn-secondary">Volver</a>
        </form>
    </div>
</body>
</html>
