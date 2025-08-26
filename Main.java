import escuela.controlador.EscuelaControlador;
import escuela.vista.EscuelaVista;

public class Main {
    public static void main(String[] args) {
        EscuelaControlador controlador = new EscuelaControlador();
        EscuelaVista vista = new EscuelaVista(controlador);
        vista.mostrarMenu();
    }
}
