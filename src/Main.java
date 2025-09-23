public class Main {
    public static void main(String[] args) {
        Registrable persona = new ReferenciaPersonal(
            2,
            "Documento nacional de identidad",
            "María Gómez",
            "3001234567"
        );

        System.out.println("Datos ingresados:");
        persona.mostrar_datos();
    }
}
