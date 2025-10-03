 class Daemon extends Proceso {
    private String servicio;

    public Daemon() {
        super();
        this.servicio = "";
    }

    public Daemon(int pid, String nombre, String servicio) {
        super(pid, nombre);
        this.servicio = servicio;
    }

    public void ejecutar() {
        System.out.println("Ejecutando daemon: " + getNombre() + " brindando servicio: " + servicio);
    }
}
