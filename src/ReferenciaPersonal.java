public class ReferenciaPersonal extends TipoIdentidad implements Registrable {
    private String nombreReferencia;
    private String telefonoReferencia;

    public ReferenciaPersonal(int id_tipo_identidad, String descripcion, String nombreReferencia, String telefonoReferencia) {
        super(id_tipo_identidad, descripcion);
        this.nombreReferencia = nombreReferencia;
        this.telefonoReferencia = telefonoReferencia;
    }

    @Override
    public void mostrar_datos() {
        super.mostrar_datos();
        System.out.println("Nombre de referencia: " + nombreReferencia);
        System.out.println("Teléfono de referencia: " + telefonoReferencia);
    }

    public void ingresar_datos() {
        System.out.println("Ingresando datos de referencia personal...");
    }
    }
