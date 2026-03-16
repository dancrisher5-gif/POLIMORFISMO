package inventario.model;

/**
 * Clase abstracta: NO se instancia directamente.
 * Define atributos comunes y obliga a las subclases a implementar ciertos métodos.
 */
public abstract class Producto implements Inventariable {

    private String id;
    private String nombre;
    protected double precioBase;   // protected: accesible por subclases
    private int cantidad;
    private String categoria;

    public Producto(String id, String nombre, double precioBase, int cantidad, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    // ---------- Inventariable (implementación común) ----------
    @Override
    public void agregarStock(int cantidad) {
        if (cantidad <= 0) return;
        this.cantidad += cantidad;
    }

    @Override
    public void reducirStock(int cantidad) {
        if (cantidad <= 0) return;
        if (cantidad > this.cantidad) {
            // evitamos negativos
            this.cantidad = 0;
        } else {
            this.cantidad -= cantidad;
        }
    }

    @Override
    public boolean estaDisponible() {
        return this.cantidad > 0;
    }

    @Override
    public int obtenerCantidadStock() {
        return this.cantidad;
    }

    /**
     * Valor total del producto en inventario = precio unitario final * stock
     * Aquí usamos polimorfismo + interfaces:
     * - Si el producto implementa Descuentable, su precio final puede cambiar.
     * - Si no, se usa precioBase.
     */
    public double calcularValorTotal() {
        return obtenerPrecioUnitarioFinal() * this.cantidad;
    }

    /**
     * Precio unitario final:
     * Si la instancia es Descuentable, tomamos su obtenerPrecioFinal() (polimorfismo).
     */
    public double obtenerPrecioUnitarioFinal() {
        if (this instanceof Descuentable) {
            return ((Descuentable) this).obtenerPrecioFinal();
        }
        return this.precioBase;
    }

    // ---------- Métodos abstractos (obligatorios en subclases) ----------
    public abstract void mostrarInformacion();
    protected abstract String obtenerDescripcionEspecifica();

    // ---------- Getters ----------
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return "Producto{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precioBase=" + precioBase +
                ", precioFinal=" + obtenerPrecioUnitarioFinal() +
                ", cantidad=" + cantidad +
                ", disponible=" + estaDisponible() +
                ", detalle='" + obtenerDescripcionEspecifica() + '\'' +
                '}';
    }
}