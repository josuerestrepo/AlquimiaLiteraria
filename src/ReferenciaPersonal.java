import java.util.Scanner;

public class ReferenciaPersonal extends TipoIdentidad implements Registrable {
    private String nombreReferencia;
    private String telefonoReferencia;

    public ReferenciaPersonal() {
        super();
        this.nombreReferencia = "";
        this.telefonoReferencia = "";
    }

    @Override
    public void ingresar_datos() {
        super.ingresar_datos(); // herencia
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre de su referencia personal: ");
        nombreReferencia = sc.nextLine();

        System.out.print("Ingrese el teléfono de su referencia personal: ");
        telefonoReferencia = sc.nextLine();
    }

    @Override
    public void mostrar_datos() {
        super.mostrar_datos(); // polimorfismo
        System.out.println("Nombre de referencia: " + nombreReferencia);
        System.out.println("Teléfono de referencia: " + telefonoReferencia);
    }
}

    

