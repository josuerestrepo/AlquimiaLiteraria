import java.util.ArrayList;

public class GestorEntidad {
    private ArrayList<Entidad> entidades;

    public GestorEntidad() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Entidad e) {
        entidades.add(e);
    }

    public void mostrarTodo() {
        for (Entidad e : entidades) {
            e.mostrarDatos();
            System.out.println();
        }
    }
}
