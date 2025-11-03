<%@page import="modelos.Examen"%>
<%@page import="modelos.Alumno"%>
<%@page import="modelos.Docente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Sistema Académico</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <style>
        h1{
            font-size: 2rem;
            font-weight: 700;
            color: #667eea;
        }
        
        h3 {
            font-size: 1.1rem;
            font-weight: 600;
            color: #4a5568;
            margin-top: 2rem;
            margin-bottom: 1rem;
            padding-bottom: 0.5rem;
            border-bottom: 3px solid #667eea;
        }
        a{
            border: none;
            border-left: 4px solid #667eea !important;
            margin-bottom: 0.5rem;
            border-radius: 8px !important;
            transition: all 0.3s ease;
            background: linear-gradient(to right, #f7fafc 0%, #edf2f7 100%);
            width: 400px !important;
        }
         a:hover {
            transform: translateX(5px);
            box-shadow: 0 4px 12px rgba(102, 126, 234, 0.2);
            border-left-color: #764ba2;
        }
        
        .table thead th{
            background:#667eea;
            color:white;
        }
    </style>
</head>
<body>
<div class="container">
    <h1 class="my-4">Sistema Académico</h1>

    <!-- Navegación CRUD -->
    <div class="list-group mb-4">
        <a href="AlumnoServlet?accion=listar" class="list-group-item list-group-item-action">Gestión de Alumnos</a>
        <a href="CarreraServlet?accion=listar" class="list-group-item list-group-item-action">Gestión de Carreras</a>
        <a href="MateriaServlet?accion=listar" class="list-group-item list-group-item-action">Gestión de Materias</a>
        <a href="FacultadServlet?accion=listar" class="list-group-item list-group-item-action">Gestión de Facultades</a>
        <a href="DocenteServlet?accion=listar" class="list-group-item list-group-item-action">Gestión de Docentes</a>
    </div>

    <!-- 1️⃣ Mesas de examen del turno Julio -->
    <h3>Mesas de Examen - Turno Julio</h3>
    <table class="table table-bordered">
        <thead >
            <tr>
                <th>Alumno</th>
                <th>Materia</th>
                <th>Nota</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Examen> examenesJulio = (List<Examen>) request.getAttribute("examenesJulio");
            if (examenesJulio != null && !examenesJulio.isEmpty()) {
                for (Examen e : examenesJulio) {
        %>
            <tr>
                <td><%= e.getAlumno().getNombre() %></td>
                <td><%= e.getMateria().getNombre() %></td>
                <td><%= e.getNota() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr><td colspan="3" class="text-center">No hay exámenes de julio</td></tr>
        <%
            }
        %>
        </tbody>
    </table>

    <!-- 2️⃣ Alumnos sin exámenes este año -->
    <h3>Alumnos sin exámenes en el año actual</h3>
    <ul class="list-group mb-4">
        <%
            List<Alumno> alumnosSinExamen = (List<Alumno>) request.getAttribute("alumnosSinExamen");
            if (alumnosSinExamen != null && !alumnosSinExamen.isEmpty()) {
                for (Alumno a : alumnosSinExamen) {
        %>
            <li class="list-group-item"><%= a.getNombre() %></li>
        <%
                }
            } else {
        %>
            <li class="list-group-item text-center">Todos los alumnos rindieron exámenes este año</li>
        <%
            }
        %>
    </ul>

    <!-- 3️⃣ Docentes que dictan más de dos materias -->
    <h3>Docentes que dictan más de dos materias</h3>
    <ul class="list-group">
        <%
            List<Docente> docentesConMasMaterias = (List<Docente>) request.getAttribute("docentesConMasMaterias");
            if (docentesConMasMaterias != null && !docentesConMasMaterias.isEmpty()) {
                for (Docente d : docentesConMasMaterias) {
        %>
            <li class="list-group-item"><%= d.getNombre() %></li>
        <%
                }
            } else {
        %>
            <li class="list-group-item text-center">No hay docentes con más de dos materias</li>
        <%
            }
        %>
    </ul>

</div>
</body>
</html>
