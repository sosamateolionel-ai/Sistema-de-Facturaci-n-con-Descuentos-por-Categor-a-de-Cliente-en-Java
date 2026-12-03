import java.util.ArrayList;
import java.util.List;

public class Factura {
    private static final double IVA = 0.21;
    private static int proximoNumero = 1;

    private static class Linea {
        private final String descripcion;
        private final int cantidad;
        private final double precioUnitario;

        Linea(String descripcion, int cantidad, double precioUnitario) {
            this.descripcion = descripcion;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
        }

        double getImporte() { return cantidad * precioUnitario; }
    }

    private Cliente cliente;
    private List<Linea> lineas = new ArrayList<>();

    // Recibe cualquier Cliente: nunca verifica de qué subclase se trata
    public Factura(Cliente cliente) {
        this.cliente = cliente;
    }

    public void agregarItem(String descripcion, int cantidad, double precioUnitario) {
        lineas.add(new Linea(descripcion, cantidad, precioUnitario));
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Linea l : lineas) {
            subtotal += l.getImporte();
        }
        return subtotal;
    }

    // El cliente decide cuánto vale su rebaja
    public double calcularDescuento() {
        double subtotal = calcularSubtotal();
        return subtotal - cliente.aplicarDescuento(subtotal);
    }

    public double calcularSubtotalConDescuento() {
        return calcularSubtotal() - calcularDescuento();
    }

    public double calcularIva() {
        return calcularSubtotalConDescuento() * IVA;
    }

    public double calcularTotal() {
        return calcularSubtotalConDescuento() + calcularIva();
    }

    public void emitir() {
        double subtotal = calcularSubtotal();
        double descuento = calcularDescuento();
        double porcentaje = subtotal == 0 ? 0 : descuento / subtotal * 100;

        System.out.println("========== FACTURA N° " + String.format("%04d", proximoNumero++) + " ==========");
        System.out.println("Cliente: " + cliente);
        for (Linea l : lineas) {
            System.out.println("   " + l.cantidad + " x " + l.descripcion + " @ $" +
                    String.format("%.2f", l.precioUnitario) + " = $" +
                    String.format("%.2f", l.getImporte()));
        }
        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("Descuento (" + String.format("%.2f", porcentaje) + "%): -$" +
                String.format("%.2f", descuento));
        System.out.println("Subtotal con descuento: $" + String.format("%.2f", calcularSubtotalConDescuento()));
        System.out.println("IVA 21%: $" + String.format("%.2f", calcularIva()));
        System.out.println("TOTAL A PAGAR: $" + String.format("%.2f", calcularTotal()));
        System.out.println();
    }
}