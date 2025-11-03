
package controladores;

import facades.MateriaFacade;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import jakarta.ejb.EJB;
import modelos.Materia;

@WebServlet(name = "MateriaServlet", urlPatterns = {"/MateriaServlet"})
public class MateriaServlet extends HttpServlet {

    @EJB
    private MateriaFacade materiaFacade;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "listar":
                listarMaterias(request, response);
                break;
            case "nuevo":
                request.getRequestDispatcher("materia/nuevo.jsp").forward(request, response);
                break;
            case "guardar":
                guardarMateria(request, response);
                break;
            case "editar":
                editarMateria(request, response);
                break;
            case "actualizar":
                actualizarMateria(request, response);
                break;
            case "eliminar":
                eliminarMateria(request, response);
                break;
            default:
                listarMaterias(request, response);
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

    private void guardarMateria(HttpServletRequest request, HttpServletResponse response) throws IOException {
    String idStr = request.getParameter("id");
    String nombre = request.getParameter("nombre");

    Materia materia;

    if (idStr == null || idStr.isEmpty()) { // Crear
        materia = new Materia();
        materia.setNombre(nombre);

        materiaFacade.create(materia);
    } else { // Actualizar
        materia = materiaFacade.find(Integer.parseInt(idStr));
        if (materia != null) {
            materia.setNombre(nombre);
            materiaFacade.edit(materia);
        } else {
            System.out.println("Materia no encontrada para id=" + idStr);
        }
    }

    response.sendRedirect(request.getContextPath() + "/MateriaServlet?accion=listar");
}

private void editarMateria(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int id = Integer.parseInt(request.getParameter("id"));
    Materia materia = materiaFacade.find(id);
    request.setAttribute("materia", materia);
    request.getRequestDispatcher("materia/editar.jsp").forward(request, response);
}

private void listarMaterias(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    List<Materia> materias = materiaFacade.findAll();
    request.setAttribute("materias", materias);
    request.getRequestDispatcher("materia/index.jsp").forward(request, response);
}


    private void actualizarMateria(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");

        Materia materia = materiaFacade.find(id);
        materia.setNombre(nombre);
        
        materiaFacade.edit(materia);
        
        response.sendRedirect("MateriaServlet?accion=listar");
    }

    private void eliminarMateria(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Materia materia = materiaFacade.find(id);
        materiaFacade.remove(materia);
        response.sendRedirect("MateriaServlet?accion=listar");
    }
}
