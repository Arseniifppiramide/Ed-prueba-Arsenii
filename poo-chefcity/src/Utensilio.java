public abstract class Utensilio implements Identificable {
    private final String id;
    private final int capacidad; // litros


    protected Utensilio(String id, int capacidad) {
        this.id = id;
        this.capacidad = capacidad;

    }

    public abstract double calcularCosteUso(int minutos);

    @Override
    public String getId() { return id; }
    public int getCapacidad() { return capacidad; }
}