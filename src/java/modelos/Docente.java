package modelos;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "docente")
public class Docente implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iddocente")
    private int iddocente;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "cargo")
    private String cargo;

    // 🔹 Relación muchos a muchos con Materia
    @ManyToMany
@JoinTable(
    name = "materia_has_docente",
    joinColumns = @JoinColumn(name = "docente_iddocente", referencedColumnName = "iddocente"),
    inverseJoinColumns = @JoinColumn(name = "materia_idmateria", referencedColumnName = "idmateria")
)
private List<Materia> materias;



    // ===== Getters y Setters =====
    public int getIddocente() {
        return iddocente;
    }

    public void setIddocente(int iddocente) {
        this.iddocente = iddocente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }

    @Override
    public String toString() {
        return "Docente{" + "iddocente=" + iddocente + ", nombre=" + nombre + ", cargo=" + cargo + '}';
    }
}
