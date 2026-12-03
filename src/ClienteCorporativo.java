public class ClienteCorporativo extends Cliente {
    private static final double DESCUENTO_BASE = 0.20;       // 20%
    private static final double DESCUENTO_VOLUMEN = 0.25;    // 25% por compras de gran volumen
    private static final double UMBRAL_VOLUMEN = 500_000;

    private String empresa;

    public ClienteCorporativo(String nombre, String dni, String empresa) {
        super(nombre, dni);
        this.empresa = empresa;
    }

    public String getEmpresa() { return empresa; }

    @Override
    public String getCategoria() { return "CORPORATIVO"; }

    @Override
    public double aplicarDescuento(double subtotal) {
        double porcentaje = subtotal >= UMBRAL_VOLUMEN ? DESCUENTO_VOLUMEN : DESCUENTO_BASE;
        return subtotal * (1 - porcentaje);
    }

    @Override
    public String toString() {
        return super.toString() + " | Empresa: " + empresa;
    }
}