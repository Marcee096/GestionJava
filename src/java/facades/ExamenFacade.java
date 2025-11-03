package facades;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import modelos.Examen;
import modelos.Alumno;
import modelos.Docente;


@Stateless
public class ExamenFacade extends AbstractFacade<Examen> {

    
    @PersistenceContext(unitName = "CruddPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ExamenFacade() {
        super(Examen.class);
    }

    /**
     * Listar exámenes del mes de julio
     */
    public List<Examen> listarExamenesMesJulio() {
        String jpql = 
            "SELECT e " +
            "FROM Examen e " +
            "JOIN FETCH e.alumno a " +
            "JOIN FETCH e.materia m " +
            "WHERE FUNCTION('MONTH', e.examenPK.fecha) = 7";

        List<Examen> resultados = em.createQuery(jpql, Examen.class)
                                   .getResultList();

       
       
        

        return resultados;
    }

    // Otros métodos pueden quedarse igual...
}
