package facades;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import modelos.Docente;

@Stateless
public class DocenteFacade extends AbstractFacade<Docente> {

    @PersistenceContext(unitName = "CruddPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DocenteFacade() {
        super(Docente.class);
    }

    /**
     * 🔹 1️⃣ Mostrar los nombres de los docentes que dictan más de dos materias.
     */
    public List<Docente> docentesConMasDeDosMaterias() {
    String jpql = 
        "SELECT d FROM Docente d JOIN d.materias m " +
        "GROUP BY d " +
        "HAVING COUNT(m) > 2";
    TypedQuery<Docente> query = em.createQuery(jpql, Docente.class);
    return query.getResultList();
}


    /**
     * 🔹 2️⃣ Listar docentes que no dictan ninguna materia (opcional adicional).
     */
    public List<Docente> docentesSinMaterias() {
        String jpql = 
            "SELECT d " +
            "FROM Docente d " +
            "WHERE d.iddocente NOT IN (" +
            "   SELECT DISTINCT m.docente.iddocente FROM Materia m" +
            ")";
        TypedQuery<Docente> query = em.createQuery(jpql, Docente.class);
        return query.getResultList();
    }
}
