package Ejercicio2;


import java.util.ArrayList;
import java.util.List;

public class Categoria {

    private int id;
    private String nombre;
    private List<Categoria> subcategorias;

    public Categoria(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.subcategorias = new ArrayList<>();
    }

    public void anadirSubcategoria(Categoria c) {
        subcategorias.add(c);
    }
}
