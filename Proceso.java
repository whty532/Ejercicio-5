abstract class Proceso {
    private int pid;
    private String nombre;

    public Proceso() {
        this.pid = 0;
        this.nombre = "";
    }

    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
    }

    public int getPid() {
        return pid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract void ejecutar();

    public String toString() {
        return "Proceso [pid=" + pid + ", nombre=" + nombre + "]";
    }
}
