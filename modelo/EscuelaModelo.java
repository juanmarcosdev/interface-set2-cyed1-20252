package escuela.modelo;

import java.util.*;

public class EscuelaModelo {
    private Set<Estudiante> estudiantesRegistro = new HashSet<>();     
    private Set<Estudiante> asistencia = new LinkedHashSet<>();        
    private Set<Estudiante> estudiantesPorNombre = new TreeSet<>();    

    public Set<Estudiante> getEstudiantesRegistro() { return estudiantesRegistro; }
    public Set<Estudiante> getAsistencia() { return asistencia; }
    public Set<Estudiante> getEstudiantesPorNombre() { return estudiantesPorNombre; }
}
