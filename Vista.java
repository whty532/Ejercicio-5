 
 import java.util.Scanner;

 class Vista {
    private Scanner sc = new Scanner(System.in);
    
    public int mostrarMenu() {
        System.out.println("Seleccione una opción:");
        System.out.println("1. Agregar Proceso CPU");
        System.out.println("2. Agregar Proceso IO");
        System.out.println("3. Agregar Daemon");
        System.out.println("4. Ejecutar Procesos");
        System.out.println("5. Salir");
        System.out.println("Elija su opción: ");
        return sc.nextInt();
    }

    public String leerString(String mensaje) {
        System.out.print(mensaje);
        sc.nextLine();
        return sc.nextLine();
    }

    public String leerInt(String mensaje) {
        System.out.print(mensaje);
        return sc.next();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
}
