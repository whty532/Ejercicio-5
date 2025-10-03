public class Main {
    public static void main(String[] args) {
        Vista vista = new Vista();
        Planificador planificador = new Planificador();
        Controlador controlador = new Controlador(vista, planificador);
        controlador.iniciar();
    }
}
