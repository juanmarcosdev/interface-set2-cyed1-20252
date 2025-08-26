package escuela.modelo;

import java.util.Objects;

public class Estudiante implements Comparable<Estudiante> {
    private String codigoEstudiantil;
    private String nombre;

    public Estudiante(String codigoEstudiantil, String nombre) {
        this.codigoEstudiantil = codigoEstudiantil;
        this.nombre = nombre;
    }

    public String getCodigoEstudiantil() { return codigoEstudiantil; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return nombre + " (Codigo: " + codigoEstudiantil + ")";
    }

    // duplicados se definen por codigo estudiantil
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Estudiante)) return false;
        Estudiante that = (Estudiante) o;
        return Objects.equals(codigoEstudiantil, that.codigoEstudiantil);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoEstudiantil);
    }

    // el comparable
    @Override
    public int compareTo(Estudiante otro) {
        return this.nombre.compareToIgnoreCase(otro.nombre);
    }
}
