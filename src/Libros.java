public class Libros extends Entidad {
    private String titulo;
    private String autor;
    private String año;

    public Libros(String titulo, String autor, String año) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
    }


    public String getTitulo() {
        return this.titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAño() {
        return this.año;
    }

    public void setAño(String año) {
        this.año = año;
    }


    @Override
    public void mostrarDatos() {
        System.out.println(" Titulo: " + titulo);
        System.out.println(" Autor: " + autor);
        System.out.println(" Año: " + año);
    }
}