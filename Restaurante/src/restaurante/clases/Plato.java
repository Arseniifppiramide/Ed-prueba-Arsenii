package restaurante.clases;

public class Plato {
    private  String nombre;
    private double precio;
    private Ingrediente[] ingredientes;


    public Plato(String nombre) {
        this.nombre = nombre;
        this.ingredientes = new Ingrediente[3];
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void add(Ingrediente ingrediente){
        /*this.ingredientes[0] = sal;
        this.ingredientes[1] = tomate;
        this.ingredientes[2] = pasta;
        Ingrediente olivas;
        this.ingredientes[3] = olivas;
*/

    }
}
