
import java.util.ArrayList;

class Planificador {
    private ArrayList<Proceso> procesos = new ArrayList<>();

    public void agregarProceso(Proceso proceso) {
        procesos.add(proceso);
    }

    public void ejecutarProcesos() {
        if (procesos.isEmpty()) {
            System.out.println("No hay procesos para ejecutar.");
            return;
        }
        else {
            for (Proceso p : procesos) {
                p.ejecutar();
            }
        }
    }
}
