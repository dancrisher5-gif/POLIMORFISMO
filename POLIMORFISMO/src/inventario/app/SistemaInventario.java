package inventario.app;

import inventario.model.Alimento;
import inventario.model.Electronico;
import inventario.model.Producto;
import inventario.model.Ropa;
import inventario.service.Inventario;

import java.time.LocalDate;

/**
 * Programa principal para demostrar polimorfismo:
 * - Se crean objetos de subclases
 * - Se almacenan como Producto
 * - Se invocan métodos comunes (mostrarInformacion, calcularValorTotal)
 */
public class SistemaInventario {

    public static void main(String[] args) {

        Inventario inv = new Inventario();

        // Instancias de subclases (polimorfismo: se guardan como Producto)
        Producto laptop = new Electronico("E-001", "Laptop", 25000.00, 5, "Electrónicos", "Lenovo", 12);
        Producto leche  = new Alimento("A-010", "Leche", 28.50, 30, "Alimentos",
                LocalDate.now().plusDays(10), true);
        Producto playera = new Ropa("R-100", "Playera", 199.99, 20, "Ropa", "M", "Algodón", "Verano");

        inv.agregarProducto(laptop);
        inv.agregarProducto(leche);
        inv.agregarProducto(playera);

        // Mostrar inventario (cada uno imprime distinto por polimorfismo)
        inv.listarProductos();

        // Calcular valor total
        System.out.println("\nValor total inventario (sin descuento): $" + inv.valorTotalInventario());

        // Aplicar descuento a los que lo soportan (Electrónico y Ropa)
        inv.aplicarDescuentoATodo(15);
        System.out.println("\nValor total inventario (con descuento a Descuentables): $" + inv.valorTotalInventario());

        // Demostrar manejo de stock (comportamiento común por interfaz Inventariable)
        System.out.println("\nReduciendo stock de leche (A-010) en 5...");
        Producto p = inv.buscarPorId("A-010");
        if (p != null) {
            p.reducirStock(5);
            p.mostrarInformacion();
        }

        // "Pruebas" rápidas con assert (activar con: Run Configurations -> VM arguments: -ea)
        assert inv.buscarPorId("E-001") != null : "Debe existir E-001";
        assert inv.eliminarPorId("R-100") : "Debe eliminar R-100";
        assert inv.buscarPorId("R-100") == null : "R-100 ya no debe existir";

        System.out.println("\n✅ Pruebas rápidas (assert) completadas. Inventario final:");
        inv.listarProductos();
    }
}