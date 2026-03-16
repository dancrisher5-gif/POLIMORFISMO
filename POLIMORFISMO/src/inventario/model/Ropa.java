package inventario.model;

/**
 * Subclase concreta: ropa.
 * Implementa Descuentable: puede aplicar descuento.
 */
public class Ropa extends Producto implements Descuentable {

    private String talla;
    private String material;
    private String temporada;
    private double porcentajeDescuento;

    public Ropa(String id, String nombre, double precioBase, int cantidad, String categoria,
                String talla, String material, String temporada) {
        super(id, nombre, precioBase, cantidad, categoria);
        this.talla = talla;
        this.material = material;
        this.temporada = temporada;
        this.porcentajeDescuento = 0.0;
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje < 0) porcentaje = 0;
        if (porcentaje > 100) porcentaje = 100;
        this.porcentajeDescuento = porcentaje;
    }

    @Override
    public double obtenerPrecioFinal() {
        return precioBase * (1 - porcentajeDescuento / 100.0);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Ropa] " + toString());
    }

    @Override
    protected String obtenerDescripcionEspecifica() {
        return "talla=" + talla + ", material=" + material +
               ", temporada=" + temporada + ", desc=" + porcentajeDescuento + "%";
    }
}