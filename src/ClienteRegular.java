public class ClienteRegular extends Cliente {
    private static final double DESCUENTO = 0.05; // 5% fijo

    public ClienteRegular(String nombre, String dni) {
        super(nombre, dni);
    }

    @Override
    public String getCategoria() { return "REGULAR"; }

    @Override
    public double aplicarDescuento(double subtotal) {
        return subtotal * (1 - DESCUENTO);
    }
}