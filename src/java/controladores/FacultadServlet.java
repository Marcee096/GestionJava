package controladores;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import modelos.Facultad;
import facades.FacultadFacade;
import modelos.Carrera;

@WebServlet(name = "FacultadServlet", urlPatterns = {"/FacultadServlet"})
public class FacultadServlet extends HttpServlet {
    //Punto 1 del trabajo práctico 4
    @EJB
    private FacultadFacade facultadFacade;

    @Override
    public void init() throws ServletException {
        // Guarda la lista de facultades en el contexto global del servidor (ServletContext)
        getServletContext().setAttribute("facultades", facultadFacade.findAll());
        System.out.println("Facultades cargadas en el contexto de la aplicación.");
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                listarFacultades(request, response);
                break;
            case "nuevo":
                nuevoFacultad(request, response);
                break;
            case "guardar":
                guardarFacultad(request, response);
                break;
            case "editar":
                editarFacultad(request, response);
                break;
            case "actualizar":
                actualizarFacultad(request, response);
                break;
            case "eliminar":
                eliminarFacultad(request, response);
                break;
            //punto 2 practico 4
            case "verCarrerasPorFacultad":
                verCarrerasPorFacultad(request, response);
                break;


            default:
                listarFacultades(request, response);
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
        return "Manejador para Facultad";
    }

    // ====== MÉTODOS ======

    private void listarFacultades(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Facultad> facultades = facultadFacade.findAll();
        request.setAttribute("facultades", facultades);
        request.getRequestDispatcher("facultad/index.jsp").forward(request, response);
    }

    private void nuevoFacultad(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("facultad/nuevo.jsp").forward(request, response);
    }

    private void guardarFacultad(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");

        if (idStr == null || idStr.isEmpty()) {
            // Crear nueva facultad
            Facultad facultad = new Facultad();
            facultad.setNombre(nombre);
            facultadFacade.create(facultad);
        } else {
            // Actualizar existente
            int id = Integer.parseInt(idStr);
            Facultad facultad = facultadFacade.find(id);
            if (facultad != null) {
                facultad.setNombre(nombre);
                facultadFacade.edit(facultad);
            }
        }

        response.sendRedirect(request.getContextPath() + "/FacultadServlet?accion=listar");
    }

    private void editarFacultad(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Facultad facultad = facultadFacade.find(id);
        request.setAttribute("facultad", facultad);
        request.getRequestDispatcher("facultad/editar.jsp").forward(request, response);
    }

    private void actualizarFacultad(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");

        Facultad facultad = facultadFacade.find(id);
        facultad.setNombre(nombre);
        facultadFacade.edit(facultad);

        response.sendRedirect(request.getContextPath() + "/FacultadServlet?accion=listar");
    }

    private void eliminarFacultad(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Facultad facultad = facultadFacade.find(id);
        facultadFacade.remove(facultad);
        response.sendRedirect(request.getContextPath() + "/FacultadServlet?accion=listar");
    }
    
    private void verCarrerasPorFacultad(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    // Obtener el parámetro de la facultad seleccionada
    int idFacultad = Integer.parseInt(request.getParameter("codigoFacu"));

    // Buscar la facultad en la base de datos
    Facultad facultad = facultadFacade.find(idFacultad);

    // Guardar la facultad seleccionada como atributo
    request.setAttribute("facultad", facultad);

    // Obtener las carreras asociadas
    List<Carrera> carreras = facultad.getCarreras();  // asumiendo que el modelo Facultad tiene ese atributo

    request.setAttribute("carreras", carreras);

    // Redirigir a la vista JSP
    request.getRequestDispatcher("facultad/ListarCarreras.jsp").forward(request, response);
}

}

