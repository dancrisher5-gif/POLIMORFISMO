package inventario.model;

/**
 * Subclase concreta que hereda de Producto.
 * Implementa Descuentable: puede aplicar descuento.
 */
public class Electronico extends Producto implements Descuentable {

    private String marca;
    private int garantiaMeses;
    private double porcentajeDescuento; // 0 a 100

    public Electronico(String id, String nombre, double precioBase, int cantidad, String categoria,
                       String marca, int garantiaMeses) {
        super(id, nombre, precioBase, cantidad, categoria);
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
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
        System.out.println("[Electrónico] " + toString());
    }

    @Override
    protected String obtenerDescripcionEspecifica() {
        return "marca=" + marca + ", garantiaMeses=" + garantiaMeses + ", desc=" + porcentajeDescuento + "%";
    }
}