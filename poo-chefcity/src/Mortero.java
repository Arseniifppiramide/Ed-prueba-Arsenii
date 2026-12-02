public class Mortero extends Utensilio{

    private boolean piedra;


    public Mortero(boolean piedra,String id, int capacidad){
        super(id, capacidad);
        this.piedra = piedra;
    }

    @Override
    public double calcularCosteUso(int minutos) {
        return 0;
    }
}
