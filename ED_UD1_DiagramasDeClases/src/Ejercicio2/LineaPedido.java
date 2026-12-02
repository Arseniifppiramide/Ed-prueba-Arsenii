package Ejercicio2;

public class LineaPedido {

    private int cantidad;
    private double precioUnitario;
    private Producto producto;

    public LineaPedido(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
        this.precioUnitario = producto.getPrecio();
    }

    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }
}

