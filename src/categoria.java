public class categoria extends Entidad {
    private int categoriaId;
    private String nombreCategoria;

    public categoria(int categoriaId, String nombreCategoria) {
        super();
        this.categoriaId = categoriaId;
        this.nombreCategoria = nombreCategoria;
    }

    @Override
    public void mostrarDatos() {
        System.out.println(" ID Categoria: " + categoriaId);
        System.out.println(" Nombre Categoría: " + nombreCategoria);
    }
}