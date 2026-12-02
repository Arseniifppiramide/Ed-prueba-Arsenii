
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Utensilio> utensilios = new ArrayList<>();

        utensilios.add(new Mortero(true, "11a",1));
        utensilios.add(new Batidora(5, "1a",1));
        utensilios.add(new Batidora(5, "2a",1));
        utensilios.add(new Horno(10, "3a",1));
        utensilios.add(new Horno(10, "4a",1));

        int minutosUso = 15;
        double gastoTotal = 0.0;

        System.out.println(" Simulación de uso (" + minutosUso + " minutos) ");

        for (Utensilio u : utensilios) {
            double coste = u.calcularCosteUso(minutosUso);
            gastoTotal = coste * minutosUso;
            System.out.printf("ID: %-8s | Coste: %.2f € %n", u.getId(),coste);
        }
        System.out.printf("Gasto total: %.2f € %n", gastoTotal);
    }
}