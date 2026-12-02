package restaurante;

import restaurante.clases.Ingrediente;
import restaurante.clases.Plato;

public class Main{

    static void main(String[] args) {
       Plato ensalada = new Plato("Ensalada");
       Ingrediente sal = new Ingrediente("Sal");
        Ingrediente tomate = new Ingrediente("tomante");
        Ingrediente lechuga = new Ingrediente("lechuga");
        Ingrediente atun = new Ingrediente("atun");

        ensalada.add(sal);
        ensalada.add(tomate);
        ensalada.add(lechuga);
        ensalada.add(atun);


        System.out.printf("Mi plato llamado %s, tiene %s,%s ,%s, %s,%s",
                ensalada.getNombre(), sal.getNombre(),tomate.getNombre(),lechuga.getNombre(),atun.getNombre());

    }
}
