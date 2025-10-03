class Controlador {
    private Vista vista;
    private Planificador planificador;
    private int pidCounter = 1;

    public Controlador() {
        this.vista = new Vista();
        this.planificador = new Planificador();
    }

    public Controlador(Vista vista, Planificador planificador) {
        this.vista = vista;
        this.planificador = planificador;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    agregarProcesoCPU();
                    break;
                case 2:
                    agregarProcesoIO();
                    break;
                case 3:
                    agregarDaemon();
                    break;
                case 4:
                    planificador.ejecutarProcesos();
                    break;
                case 5:
                    vista.mostrarMensaje("Saliendo del sistema...");
                    break;
                default:
                    vista.mostrarMensaje("Opción inválida. Intente de nuevo.");
            }  
        } while (opcion != 5);
    }

    private void agregarProcesoCPU() {
        String nombre = vista.leerString("Ingrese el nombre del proceso CPU: ");
        int intensidadCalculo = Integer.parseInt(vista.leerInt("Ingrese la intensidad de cálculo: "));
        ProcesoCPU procesoCPU = new ProcesoCPU(pidCounter++, nombre, intensidadCalculo);
        planificador.agregarProceso(new ProcesoCPU(pidCounter++, nombre, intensidadCalculo));
        vista.mostrarMensaje("Proceso CPU agregado: " + procesoCPU);
    }

    private void agregarProcesoIO(){
        String nombre = vista.leerString("Ingrese el nombre del proceso IO: ");
        String dispositivo = vista.leerString("Ingrese el dispositivo asociado: ");
        ProcesoIO procesoIO = new ProcesoIO(pidCounter++, nombre, dispositivo);
        planificador.agregarProceso(new ProcesoIO(pidCounter++, nombre, dispositivo));
        vista.mostrarMensaje("Proceso IO agregado: " + procesoIO);
    }

    private void agregarDaemon() {
        String nombre = vista.leerString("Ingrese el nombre del daemon: ");
        String servicio = vista.leerString("Ingrese el servicio brindado: ");
        planificador.agregarProceso(new Daemon(pidCounter++, nombre, servicio));
    }
}
