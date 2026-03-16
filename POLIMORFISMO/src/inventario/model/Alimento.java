package inventario.model;

import java.time.LocalDate;

/**
 * Subclase concreta: alimentos.
 * Ojo: NO implementa Descuentable (para mostrar que no todos tienen descuento).
 */
public class Alimento extends Producto {

    private LocalDate fechaCaducidad;
    private boolean refrigerado;

    public Alimento(String id, String nombre, double precioBase, int cantidad, String categoria,
                    LocalDate fechaCaducidad, boolean refrigerado) {
        super(id, nombre, precioBase, cantidad, categoria);
        this.fechaCaducidad = fechaCaducidad;
        this.refrigerado = refrigerado;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Alimento] " + toString());
    }

    @Override
    protected String obtenerDescripcionEspecifica() {
        return "caduca=" + fechaCaducidad + ", refrigerado=" + refrigerado;
    }
}
