public class TipoIdentidad {
    private int id_tipo_identidad;
    private String descripcion;

    public TipoIdentidad(int id_tipo_identidad, String descripcion) {
        this.id_tipo_identidad = id_tipo_identidad;
        this.descripcion = descripcion;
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

    public void mostrar_datos() {
        System.out.println("Tipo de identidad: " + id_tipo_identidad);
        System.out.println("Descripción: " + descripcion);
    }
}