package controladores;

import facades.AlumnoFacade;
import facades.CarreraFacade;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import jakarta.ejb.EJB;
import modelos.Alumno;
import modelos.Carrera;

@WebServlet(name = "AlumnoServlet", urlPatterns = {"/AlumnoServlet"})
public class AlumnoServlet extends HttpServlet {

    @EJB
    private AlumnoFacade alumnoFacade;
    @EJB
    private CarreraFacade carreraFacade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                listarAlumnos(request, response);
                break;
            case "nuevo":
                crear(request,response);
                //request.getRequestDispatcher("alumno/nuevo.jsp").forward(request, response);
                break;
            case "guardar":
                guardarAlumno(request, response);
                break;
            case "editar":
                editarAlumno(request, response);
                break;
            case "actualizar":
                actualizarAlumno(request, response);
                break;
            case "eliminar":
                eliminarAlumno(request, response);
                break;
            default:
                listarAlumnos(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

    private void listarAlumnos(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Alumno> alumnos = alumnoFacade.findAll();
        request.setAttribute("alumnos", alumnos);
        request.getRequestDispatcher("alumno/index.jsp").forward(request, response);
    }

    private void guardarAlumno(HttpServletRequest request, HttpServletResponse response)
        throws IOException {

    String idStr = request.getParameter("id");
    String nombre = request.getParameter("nombre");
    String registro = request.getParameter("registro");

    Alumno alumno;
    if (idStr == null || idStr.isEmpty()) { // Crear
        alumno = new Alumno();
        alumno.setNombre(nombre);
        alumno.setRegistro(registro);

        // Validar y asignar la carrera
        String carreraIdStr = request.getParameter("carreraId");
        if (carreraIdStr != null && !carreraIdStr.isEmpty()) {
            int carreraId = Integer.parseInt(carreraIdStr);
            Carrera carrera = carreraFacade.find(carreraId);
            if (carrera != null) {
                alumno.setCarreraIdcarrera(carrera);
            } else {
                System.out.println("Carrera no encontrada para id=" + carreraId);
            }
        } else {
            System.out.println("No se seleccionó ninguna carrera");
        }

        alumnoFacade.create(alumno);

    } else { // Actualizar
        alumno = alumnoFacade.find(Integer.parseInt(idStr));
        if (alumno != null) {
            alumno.setNombre(nombre);
            alumno.setRegistro(registro);

            // Validar y asignar la carrera
            String carreraIdStr = request.getParameter("carreraId");
            if (carreraIdStr != null && !carreraIdStr.isEmpty()) {
                int carreraId = Integer.parseInt(carreraIdStr);
                Carrera carrera = carreraFacade.find(carreraId);
                if (carrera != null) {
                    alumno.setCarreraIdcarrera(carrera);
                } else {
                    System.out.println("Carrera no encontrada para id=" + carreraId);
                }
            } else {
                System.out.println("No se seleccionó ninguna carrera");
            }

            alumnoFacade.edit(alumno);
        }
    }

    response.sendRedirect(request.getContextPath() + "/AlumnoServlet?accion=listar");
}


    private void editarAlumno(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    int id = Integer.parseInt(request.getParameter("id"));
    Alumno alumno = alumnoFacade.find(id);

    request.setAttribute("alumno", alumno);

    List<Carrera> carreras = carreraFacade.findAll();
    request.setAttribute("carreras", carreras);
    request.getRequestDispatcher("alumno/editar.jsp").forward(request, response);
}


    private void actualizarAlumno(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
    
    int id = Integer.parseInt(request.getParameter("id"));
    String nombre = request.getParameter("nombre");
    String registro = request.getParameter("registro");
    String carreraIdStr = request.getParameter("carreraId"); 

    Alumno alumno = alumnoFacade.find(id);
    if (alumno != null) {
        alumno.setNombre(nombre);
        alumno.setRegistro(registro);

        if (carreraIdStr != null && !carreraIdStr.isEmpty()) {
            int carreraId = Integer.parseInt(carreraIdStr);
            Carrera carrera = carreraFacade.find(carreraId);
            if (carrera != null) {
                alumno.setCarreraIdcarrera(carrera);
            } else {
                System.out.println("Carrera no encontrada para id=" + carreraId);
            }
        }

        alumnoFacade.edit(alumno);
    }

    response.sendRedirect(request.getContextPath() + "/AlumnoServlet?accion=listar");
}


    private void eliminarAlumno(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Alumno alumno = alumnoFacade.find(id);
        alumnoFacade.remove(alumno);
        response.sendRedirect("AlumnoServlet?accion=listar");
    }
    private void crear(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Carrera> carreras = carreraFacade.findAll();
        request.setAttribute("carreras", carreras);
        // Reutilizamos el mismo formulario para crear y editar
        request.getRequestDispatcher("alumno/nuevo.jsp").forward(request, response);
    }
}
