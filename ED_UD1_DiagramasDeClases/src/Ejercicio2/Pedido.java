package Ejercicio2;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private int id;
    private LocalDate fecha;
    private List<LineaPedido> lineas;

    public Pedido(int id) {
        this.id = id;
        this.fecha = LocalDate.now();
        this.lineas = new ArrayList<>();
    }

    public void anadirLinea(LineaPedido linea) {
        lineas.add(linea);
    }

    public double calcularTotal() {
        double total = 0;

        for (LineaPedido linea : lineas) {
            total += linea.calcularSubtotal();
        }

        return total;
    }
}

