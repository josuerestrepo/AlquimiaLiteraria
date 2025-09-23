class Prestamo extends Transaccion {
    private int diasPlazo;

    public Prestamo(Cliente cliente, double monto, String fecha, int diasPlazo) {
        super(cliente, monto, fecha);
        this.diasPlazo = diasPlazo;
    }

    @Override
    public void procesar() {
        System.out.println("Procesando préstamo de $" + monto);
        System.out.println("El cliente debe devolverlo en " + diasPlazo + " días.");
    }
}
