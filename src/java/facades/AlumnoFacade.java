package facades;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import modelos.Alumno;

@Stateless
public class AlumnoFacade extends AbstractFacade<Alumno> {

    @PersistenceContext(unitName = "CruddPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AlumnoFacade() {
        super(Alumno.class);
    }

    /**
     * 1️⃣ Listar alumnos que no hayan rendido ninguna materia durante el año en curso.
     */
    public List<Alumno> alumnosSinExamenesAnioActual() {
        String jpql = 
            "SELECT a " +
            "FROM Alumno a " +
            "WHERE a.idalumno NOT IN (" +
            "   SELECT DISTINCT e.alumno.idalumno " +
            "   FROM Examen e " +
            "   WHERE FUNCTION('YEAR', e.examenPK.fecha) = FUNCTION('YEAR', CURRENT_DATE)" +
            ")";
        return em.createQuery(jpql, Alumno.class).getResultList();
    }

    /**
     * 2️⃣ Listar alumnos con nota mayor o igual a un valor mínimo.
     */
    public List<Alumno> alumnosConNotaMayorA(double notaMinima) {
        String jpql =
            "SELECT DISTINCT e.alumno " +
            "FROM Examen e " +
            "WHERE e.nota >= :notaMinima";
        TypedQuery<Alumno> query = em.createQuery(jpql, Alumno.class);
        query.setParameter("notaMinima", notaMinima);
        return query.getResultList();
    }

    /**
     * 3️⃣ Listar alumnos que rindieron en un mes específico (opcional)
     */
    public List<Alumno> alumnosPorMes(int mes) {
        String jpql =
            "SELECT DISTINCT e.alumno " +
            "FROM Examen e " +
            "WHERE FUNCTION('MONTH', e.examenPK.fecha) = :mes";
        TypedQuery<Alumno> query = em.createQuery(jpql, Alumno.class);
        query.setParameter("mes", mes);
        return query.getResultList();
    }
}

