// Cliente.java
public class Cliente {
    private String nombre;
    private String identidad;
    private String direccion;
    private String telefono;

    public Cliente(String nombre, String identidad, String direccion, String telefono) {
        this.nombre = nombre;
        this.identidad = identidad;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getIdentidad() { return identidad; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setIdentidad(String identidad) { this.identidad = identidad; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public void mostrarDatos() {
        System.out.println("Cliente:");
        System.out.println("  Nombre: " + nombre);
        System.out.println("  Identidad: " + identidad);
        System.out.println("  Direccion: " + direccion);
        System.out.println("  Telefono: " + telefono);
    }
}
