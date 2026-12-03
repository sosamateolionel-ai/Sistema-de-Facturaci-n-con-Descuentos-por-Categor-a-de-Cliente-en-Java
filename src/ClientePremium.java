public class ClientePremium extends Cliente {
    private static final double DESCUENTO_BASE = 0.15;      // 15%
    private static final double DESCUENTO_EXTRA = 0.05;     // +5% en compras grandes
    private static final double UMBRAL_EXTRA = 100_000;

    public ClientePremium(String nombre, String dni) {
        super(nombre, dni);
    }

    @Override
    public String getCategoria() { return "PREMIUM"; }

    @Override
    public double aplicarDescuento(double subtotal) {
        double porcentaje = DESCUENTO_BASE + (subtotal >= UMBRAL_EXTRA ? DESCUENTO_EXTRA : 0);
        return subtotal * (1 - porcentaje);
    }
}