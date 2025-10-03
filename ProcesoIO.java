 class ProcesoIO extends Proceso {
    private String dispositivo;

    public ProcesoIO() {
        super();
        this.dispositivo = "";
    }

    public ProcesoIO(int pid, String nombre, String dispositivo) {
        super(pid, nombre);
        this.dispositivo = dispositivo;
    }

    public void ejecutar() {
        System.out.println("Ejecutando proceso IO: " + getNombre() + " en dispositivo: " + dispositivo);
    }
}
