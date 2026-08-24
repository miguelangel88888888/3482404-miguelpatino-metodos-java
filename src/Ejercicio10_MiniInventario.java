import java.util.ArrayList;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

public class Ejercicio10_MiniInventario {
    public static void agregarProducto(ArrayList<Producto> productos, Producto p) {
        productos.add(p);
    }

    public static double calcularValorTotalInventario(ArrayList<Producto> productos) {
        double total = 0;
        for (Producto p : productos) total += p.precio * p.cantidad;
        return total;
    }

    public static void mostrarInventario(ArrayList<Producto> productos) {
        System.out.println("Inventario actual:");
        for (Producto p : productos)
            System.out.println(p.nombre + " - $" + p.precio + " x " + p.cantidad);
    }

    public static void main(String[] args) {
        ArrayList<Producto> lista = new ArrayList<>();
        agregarProducto(lista, new Producto("Cuaderno", 2500, 10));
        agregarProducto(lista, new Producto("Lapicero", 1200, 20));
        mostrarInventario(lista);
        System.out.println("Valor total del inventario: $" + calcularValorTotalInventario(lista));
    }
}

