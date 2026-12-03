public abstract class Cliente {
    protected String nombre;
    protected String dni;

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }

    // Devuelve el subtotal ya con la rebaja de la categoría
    public abstract double aplicarDescuento(double subtotal);

    public abstract String getCategoria();

    @Override
    public String toString() {
        return nombre + " (DNI " + dni + ") | Categoría: " + getCategoria();
    }
}