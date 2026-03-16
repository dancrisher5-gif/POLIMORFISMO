package inventario.model;

/**
 * Interfaz que define el comportamiento común para manejar stock.
 * (Contrato: cualquier producto inventariable debe poder modificar y consultar existencias)
 */
public interface Inventariable {
    void agregarStock(int cantidad);
    void reducirStock(int cantidad);
    boolean estaDisponible();
    int obtenerCantidadStock();
}