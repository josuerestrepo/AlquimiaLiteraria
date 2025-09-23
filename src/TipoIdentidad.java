import java.util.Scanner;

public class TipoIdentidad {
    private int id_tipo_identidad;
    private String descripcion;

    public TipoIdentidad() {
        this.id_tipo_identidad = 0;
        this.descripcion = "";
    }

    public int getId_tipo_identidad() {
        return id_tipo_identidad;
    }

    public void setId_tipo_identidad(int id_tipo_identidad) {
        this.id_tipo_identidad = id_tipo_identidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void ingresar_datos() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de su tipo de identidad (1: Pasaporte, 2: Cédula, 3: Otro): ");
        id_tipo_identidad = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        System.out.print("Ingrese una descripción de su identidad: ");
        descripcion = sc.nextLine();
    }

    public void mostrar_datos() {
        System.out.println("Tipo de identidad: " + id_tipo_identidad);
        System.out.println("Descripción: " + descripcion);
    }
}
