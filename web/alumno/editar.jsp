
<%@page import="modelos.Alumno"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Editar Alumno</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h1 class="mb-4">Editar Alumno</h1>

    <c:choose>
        <c:when test="${not empty alumno}">
            <form action="AlumnoServlet?accion=actualizar" method="post">

                <!-- Campo oculto con el ID -->
                <input type="hidden" name="id" value="${alumno.idalumno}" />

                <!-- Nombre -->
                <div class="mb-3">
                    <label for="nombre" class="form-label">Nombre:</label>
                    <input type="text" id="nombre" name="nombre"
                           class="form-control"
                           value="${alumno.nombre}" required>
                </div>

                <!-- Registro -->
                <div class="mb-3">
                    <label for="registro" class="form-label">Registro:</label>
                    <input type="text" id="registro" name="registro"
                           class="form-control"
                           value="${alumno.registro}" required>
                </div>

                <!-- Carrera -->
                <div class="mb-3">
                <label for="carreraId" class="form-label">Carrera:</label>
                <select id="carreraId" name="carreraId" class="form-select" required>
                    <option value="">-- Seleccione una carrera --</option>

                    <c:forEach var="c" items="${carreras}">
                        <c:set var="selected" value="" />
                        <c:if test="${not empty alumno.carreraIdcarrera and c.idcarrera == alumno.carreraIdcarrera.idcarrera}">
                            <c:set var="selected" value="selected" />
                        </c:if>
                        <option value="${c.idcarrera}" ${selected}>
                            <c:out value="${c.nombre}" />
                        </option>
                    </c:forEach>
                </select>
            </div>

                <!-- Botones -->
                <button type="submit" class="btn btn-primary">Actualizar</button>
                <a href="AlumnoServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
            </form>
        </c:when>
    </c:choose>
</div>
</body>
</html>
