package controladores;

import modelos.Alumno;
import modelos.Docente;
import modelos.Examen;
import facades.AlumnoFacade;
import facades.DocenteFacade;
import facades.ExamenFacade;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "IndexServlet", urlPatterns = {"/IndexServlet"})
public class PrincipalServlet extends HttpServlet {

    @EJB
    private ExamenFacade examenFacade;

    @EJB
    private AlumnoFacade alumnoFacade;

    @EJB
    private DocenteFacade docenteFacade;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        
        // 1️⃣ Exámenes de julio
        List<Examen> examenesJulio = examenFacade.listarExamenesMesJulio();
        request.setAttribute("examenesJulio", examenesJulio);

        // 2️⃣ Alumnos sin exámenes en el año actual
        List<Alumno> alumnosSinExamen = alumnoFacade.alumnosSinExamenesAnioActual();
        request.setAttribute("alumnosSinExamen", alumnosSinExamen);

        // 3️⃣ Docentes que dictan más de dos materias
        List<Docente> docentesConMasMaterias = docenteFacade.docentesConMasDeDosMaterias();
        request.setAttribute("docentesConMasMaterias", docentesConMasMaterias);

        // Forward a JSP
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
