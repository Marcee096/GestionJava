
package controladores;

import facades.CarreraFacade;
import facades.FacultadFacade;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import jakarta.ejb.EJB;
import modelos.Carrera;
import modelos.Facultad;

@WebServlet(name = "CarreraServlet", urlPatterns = {"/CarreraServlet"})
public class CarreraServlet extends HttpServlet {

    @EJB
    private CarreraFacade carreraFacade;
    @EJB
    private FacultadFacade facultadFacade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
    case "listar":
        listarCarreras(request, response);
        break;
    case "nuevo":
        List<Facultad> facultades = facultadFacade.findAll();
        request.setAttribute("facultades", facultades);
        request.getRequestDispatcher("carrera/nuevo.jsp").forward(request, response);
        break;
    case "guardar":
        guardarCarrera(request, response);
        break;
    case "editar":
        editarCarrera(request, response);
        break;
    case "actualizar":
        actualizarCarrera(request, response);
        break;
    case "eliminar":
        eliminarCarrera(request, response);
        break;
    default:
        listarCarreras(request, response);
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

    private void listarCarreras(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Carrera> carreras = carreraFacade.findAll();
        request.setAttribute("carreras", carreras);
        request.getRequestDispatcher("carrera/index.jsp").forward(request, response);
    }

   private void guardarCarrera(HttpServletRequest request, HttpServletResponse response)
        throws IOException {

    String idStr = request.getParameter("id");
    String nombre = request.getParameter("nombre");
    String facultadIdStr = request.getParameter("facultad_idfacultad");

    Carrera carrera;
    if (idStr == null || idStr.isEmpty()) {
        // 👉 Crear nueva carrera
        carrera = new Carrera();
        carrera.setNombre(nombre);

        // Validar y asignar la facultad
        if (facultadIdStr != null && !facultadIdStr.isEmpty()) {
            int idFacultad = Integer.parseInt(facultadIdStr);
            Facultad facultad = facultadFacade.find(idFacultad);
            if (facultad != null) {
                carrera.setFacultadIdfacultad(facultad);
            } else {
                System.out.println("⚠️ Facultad no encontrada para id=" + idFacultad);
            }
        } else {
            System.out.println("⚠️ No se seleccionó ninguna facultad");
        }

        carreraFacade.create(carrera);
        System.out.println("✅ Carrera creada correctamente: " + nombre);

    } else {
        // 👉 Actualizar carrera existente
        int id = Integer.parseInt(idStr);
        carrera = carreraFacade.find(id);
        if (carrera != null) {
            carrera.setNombre(nombre);

            // Validar y asignar la facultad
            if (facultadIdStr != null && !facultadIdStr.isEmpty()) {
                int idFacultad = Integer.parseInt(facultadIdStr);
                Facultad facultad = facultadFacade.find(idFacultad);
                if (facultad != null) {
                    carrera.setFacultadIdfacultad(facultad);
                } else {
                    System.out.println("⚠️ Facultad no encontrada para id=" + idFacultad);
                }
            } else {
                System.out.println("⚠️ No se seleccionó ninguna facultad");
            }

            carreraFacade.edit(carrera);
            System.out.println("✏️ Carrera actualizada correctamente: " + nombre);
        } else {
            System.out.println("❌ Carrera no encontrada para id=" + idStr);
        }
    }

    // Redirigir a la lista
    response.sendRedirect(request.getContextPath() + "/CarreraServlet?accion=listar");
}



    private void editarCarrera(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Carrera carrera = carreraFacade.find(id);
        request.setAttribute("carrera", carrera);
        request.getRequestDispatcher("carrera/editar.jsp").forward(request, response);
    }

    private void actualizarCarrera(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");

        Carrera carrera = carreraFacade.find(id);
        carrera.setNombre(nombre);
        
        carreraFacade.edit(carrera);
        
        response.sendRedirect("CarreraServlet?accion=listar");
    }

    private void eliminarCarrera(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Carrera carrera = carreraFacade.find(id);
        carreraFacade.remove(carrera);
        response.sendRedirect("CarreraServlet?accion=listar");
    }
}
