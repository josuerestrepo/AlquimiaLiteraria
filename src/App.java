import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        System.out.println("\n Gestion de Entidades (Polimorfismo)");
        GestorEntidad gestor = new GestorEntidad();

        Libros libro1 = new Libros("El principito", "Antoine de Saint-Exupery", "1943");
        categoria categoria1 = new categoria(101, "Ficcion");


        gestor.agregarEntidad(libro1);
        gestor.agregarEntidad(categoria1);

        gestor.mostrarTodo();

        System.out.println("\n Transacciones (Herencia) ");
        Cliente cliente1 = new Cliente("Santiago Sanchez", "1011511689", "Avenida Siempre Viva 742", "3226551343");
        cliente1.mostrarDatos();
        
        Transaccion compra1 = new Compra(cliente1, 75.50, "24-09-2025", libro1.getTitulo());
        Transaccion prestamo1 = new Prestamo(cliente1, 500.00, "24-09-2025", 30);
        
        System.out.println("\n> Detalles de la Compra:");
        compra1.mostrarInfo();
        compra1.procesar();
        
        System.out.println("\n> Detalles del Prestamo:");
        prestamo1.mostrarInfo();
        prestamo1.procesar();

        System.out.println("\n Referencia Personal (Interface 'Registrable') ");

        Registrable miReferencia = new ReferenciaPersonal(
            1,
            "Documento de identificacion personal",
            "Juan Restrepo",
            "3001234567"
        );

        miReferencia.mostrar_datos();
    }
}