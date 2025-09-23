public class Libros extends Entidad {
    private String titulo;
    private String autor;
    private String año;

    public Libros(String titulo, String autor, String año) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("📚 Título: " + titulo);
        System.out.println("✍️ Autor: " + autor);
        System.out.println("📅 Año: " + año);
    }
}