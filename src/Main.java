public class Main {
    public static void main(String[] args) {
        Registrable persona = new ReferenciaPersonal(); // polimorfismo
        persona.ingresar_datos();
        System.out.println("\nDatos ingresados:");
        persona.mostrar_datos();
    }
}
