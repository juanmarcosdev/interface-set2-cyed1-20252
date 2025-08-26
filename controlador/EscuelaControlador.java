package escuela.controlador;

import escuela.modelo.EscuelaModelo;
import escuela.modelo.Estudiante;

public class EscuelaControlador {
    private EscuelaModelo modelo = new EscuelaModelo();


    public boolean registrarEstudiante(String codigoEstudiantil, String nombre) {
        Estudiante e = new Estudiante(codigoEstudiantil, nombre);
        boolean agregado = modelo.getEstudiantesRegistro().add(e);
        if (agregado) {
            modelo.getEstudiantesPorNombre().add(e); 
        }
        return agregado;
    }


    public boolean marcarAsistencia(String codigoEstudiantil) {
        for (Estudiante e : modelo.getEstudiantesRegistro()) {
            if (e.getCodigoEstudiantil().equalsIgnoreCase(codigoEstudiantil)) {
                return modelo.getAsistencia().add(e);
            }
        }
        return false; 
    }


    public void mostrarEstudiantesRegistro() {
        System.out.println("Registro general (codigos estudiantiles):");
        modelo.getEstudiantesRegistro().forEach(System.out::println);
    }

    public void mostrarAsistencia() {
        System.out.println("Lista de asistencia (orden de llegada):");
        modelo.getAsistencia().forEach(System.out::println);
    }

    public void mostrarEstudiantesPorNombre() {
        System.out.println("Estudiantes ordenados alfabeticamente (por nombre):");
        modelo.getEstudiantesPorNombre().forEach(System.out::println);
    }
}
