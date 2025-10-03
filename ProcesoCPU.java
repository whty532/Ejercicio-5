 class ProcesoCPU extends Proceso {
    private int intensidadCalculo;

    public ProcesoCPU() {
        super();
        this.intensidadCalculo = 0;
    }

    public ProcesoCPU(int pid, String nombre, int intensidadCalculo) {
        super(pid, nombre);
        this.intensidadCalculo = intensidadCalculo;
    }

    public void ejecutar() {
        System.out.println("Ejecutando proceso CPU: " + getNombre() + " con intensidad de cálculo: " + intensidadCalculo);
    }


    
}
