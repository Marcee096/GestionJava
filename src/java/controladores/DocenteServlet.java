package controladores;

import modelos.Docente;
import facades.DocenteFacade;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "DocenteServlet", urlPatterns = {"/DocenteServlet"})
public class DocenteServlet extends HttpServlet {

    @EJB
    private DocenteFacade docenteFacade;

    @Override
    public void init() throws ServletException {
        // Cargar docentes al iniciar la aplicación
        getServletContext().setAttribute("docentes", docenteFacade.findAll());
        System.out.println("Docentes cargados en el contexto de la aplicación.");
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
                listarDocentes(request, response);
                break;
            case "nuevo":
                nuevoDocente(request, response);
                break;
            case "guardar":
                guardarDocente(request, response);
                break;
            case "editar":
                editarDocente(request, response);
                break;
            case "actualizar":
                actualizarDocente(request, response);
                break;
            case "eliminar":
                eliminarDocente(request, response);
                break;
            default:
                listarDocentes(request, response);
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
        return "Manejador para Docente";
    }

    // ====== MÉTODOS CRUD ======

    private void listarDocentes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Docente> docentes = docenteFacade.findAll();
        request.setAttribute("docentes", docentes);
        request.getRequestDispatcher("docente/index.jsp").forward(request, response);
    }

    private void nuevoDocente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("docente/nuevo.jsp").forward(request, response);
    }

    private void guardarDocente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String cargo = request.getParameter("cargo");

        if (idStr == null || idStr.isEmpty()) {
            // Crear nuevo docente
            Docente docente = new Docente();
            docente.setNombre(nombre);
            docente.setCargo(cargo);
            docenteFacade.create(docente);
        } else {
            // Actualizar existente
            int id = Integer.parseInt(idStr);
            Docente docente = docenteFacade.find(id);
            if (docente != null) {
                docente.setNombre(nombre);
                docente.setCargo(cargo);
                docenteFacade.edit(docente);
            }
        }

        response.sendRedirect(request.getContextPath() + "/DocenteServlet?accion=listar");
    }

    private void editarDocente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Docente docente = docenteFacade.find(id);
        request.setAttribute("docente", docente);
        request.getRequestDispatcher("docente/editar.jsp").forward(request, response);
    }

    private void actualizarDocente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String cargo = request.getParameter("cargo");

        Docente docente = docenteFacade.find(id);
        docente.setNombre(nombre);
        docente.setCargo(cargo);
        docenteFacade.edit(docente);

        response.sendRedirect(request.getContextPath() + "/DocenteServlet?accion=listar");
    }

    private void eliminarDocente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Docente docente = docenteFacade.find(id);
        docenteFacade.remove(docente);
        response.sendRedirect(request.getContextPath() + "/DocenteServlet?accion=listar");
    }
}

