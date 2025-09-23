public class App {
    public static void main(String[] args) {
        GestorEntidad gestor = new GestorEntidad();

        Libros libro1 = new Libros("Cien años de soledad", "Gabriel García Márquez", "1967");
        Libros libro2 = new Libros("Don Quijote", "Miguel de Cervantes", "1605");
        categoria categoria1 = new categoria(1, "Novela");
        categoria categoria2 = new categoria(2, "Clásico");

        libro1.mostrarDatos();
        libro2.mostrarDatos();
        gestor.agregarEntidad(categoria1);
        gestor.agregarEntidad(categoria2);

        gestor.mostrarTodo();
    }
}
