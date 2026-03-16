package inventario.model;

/**
 * Interfaz para productos que permiten aplicar descuentos.
 * No todos los productos tienen por qué tener descuento (ej. alimentos).
 */
public interface Descuentable {
    void aplicarDescuento(double porcentaje);
    double obtenerPrecioFinal();
}