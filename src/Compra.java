class Compra extends Transaccion {
    private String producto;

    public Compra(Cliente cliente, double monto, String fecha, String producto) {
        super(cliente, monto, fecha); // Llama al constructor de Transaccion
        this.producto = producto;
    }

    @Override
    public void procesar() {
        System.out.println("Procesando compra del producto: " + producto);
        System.out.println("El cliente pagó $" + monto);
    }
}
