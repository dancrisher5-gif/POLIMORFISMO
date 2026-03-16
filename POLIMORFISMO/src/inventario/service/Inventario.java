package inventario.service;

import inventario.model.Descuentable;
import inventario.model.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona el inventario usando una lista polimórfica:
 * List<Producto> puede contener Electronico, Alimento, Ropa, etc.
 */
public class Inventario {

    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        if (p == null) return;
        productos.add(p);
    }

    public Producto buscarPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    public boolean eliminarPorId(String id) {
        Producto p = buscarPorId(id);
        if (p != null) {
            productos.remove(p);
            return true;
        }
        return false;
    }

    public void listarProductos() {
        System.out.println("=== LISTA DE PRODUCTOS (polimorfismo) ===");
        for (Producto p : productos) {
            // Polimorfismo: cada subclase imprime distinto porque sobrescribe mostrarInformacion()
            p.mostrarInformacion();
        }
    }

    public double valorTotalInventario() {
        double total = 0;
        for (Producto p : productos) {
            // Polimorfismo + posible descuento (si implementa Descuentable)
            total += p.calcularValorTotal();
        }
        return total;
    }

    /**
     * Aplica descuento únicamente a productos que implementan la interfaz Descuentable.
     */
    public void aplicarDescuentoATodo(double porcentaje) {
        for (Producto p : productos) {
            if (p instanceof Descuentable) {
                ((Descuentable) p).aplicarDescuento(porcentaje);
            }
        }
    }

    public List<Producto> getProductos() {
        return productos;
    }
}
