import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Factura> emitidas = new ArrayList<>();

        Cliente laura = new ClienteRegular("Laura Gómez", "30111222");
        Cliente carlos = new ClientePremium("Carlos Pérez", "28333444");
        Cliente marta = new ClienteCorporativo("Marta Díaz", "27555666", "Constructora Delta");

        System.out.println("=== MISMA COMPRA, DISTINTOS CLIENTES ===\n");
        Cliente[] clientes = { laura, carlos, marta };
        for (Cliente c : clientes) {
            Factura f = new Factura(c);
            f.agregarItem("Camisa lisa", 2, 15000);
            f.agregarItem("Pantalón", 1, 35000);
            f.emitir();
            emitidas.add(f);
        }

        System.out.println("=== CAMBIO DE CATEGORÍA ===\n");
        Cliente julian = new ClienteRegular("Julián Torres", "31777888");
        Factura antes = new Factura(julian);
        antes.agregarItem("Campera", 1, 120000);
        antes.emitir();
        emitidas.add(antes);

        julian = new ClientePremium("Julián Torres", "31777888"); // el cliente fue ascendido
        Factura despues = new Factura(julian);
        despues.agregarItem("Campera", 1, 120000);
        despues.emitir();
        emitidas.add(despues);

        System.out.println("=== COMPRA CORPORATIVA POR VOLUMEN ===\n");
        Factura grande = new Factura(marta);
        grande.agregarItem("Uniforme de trabajo", 10, 60000);
        grande.emitir();
        emitidas.add(grande);

        double totalFacturado = 0;
        double totalDescuentos = 0;
        for (Factura f : emitidas) {
            totalFacturado += f.calcularTotal();
            totalDescuentos += f.calcularDescuento();
        }
        System.out.println("=== RESUMEN ===");
        System.out.println("Facturas emitidas: " + emitidas.size());
        System.out.println("Descuentos otorgados: $" + String.format("%.2f", totalDescuentos));
        System.out.println("Total facturado: $" + String.format("%.2f", totalFacturado));
    }
}