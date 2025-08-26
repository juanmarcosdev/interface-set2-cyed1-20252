package escuela.vista;

import escuela.controlador.EscuelaControlador;
import java.util.Scanner;

public class EscuelaVista {
    private EscuelaControlador controlador;
    private Scanner scanner = new Scanner(System.in);

    public EscuelaVista(EscuelaControlador controlador) {
        this.controlador = controlador;
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===== MENU ESCUELA =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Marcar asistencia");
            System.out.println("3. Ver estudiantes (registro general)");
            System.out.println("4. Ver asistencia");
            System.out.println("5. Ver listado alfabetico de estudiantes");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Codigo estudiantil: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    if (controlador.registrarEstudiante(codigo, nombre))
                        System.out.println("Estudiante registrado.");
                    else
                        System.out.println("Ese estudiante ya existe en el registro, no puede registrarse ");
                }
                case 2 -> {
                    System.out.print("Codigo estudiantil (para marcar asistencia): ");
                    String codigo = scanner.nextLine();
                    if (controlador.marcarAsistencia(codigo))
                        System.out.println("Asistencia marcada.");
                    else
                        System.out.println("Error: estudiante no encontrado o ya marco la asistencia en lista.");
                }
                case 3 -> controlador.mostrarEstudiantesRegistro();
                case 4 -> controlador.mostrarAsistencia();
                case 5 -> controlador.mostrarEstudiantesPorNombre();
                case 0 -> System.out.println("Chaoo");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }
}
