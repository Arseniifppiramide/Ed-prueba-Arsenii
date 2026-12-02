public class Horno extends Utensilio{
    private int numeroDeBandejas;


    public Horno(int numeroDeBandejas,String id, int capacidad){
        super(id, capacidad);
        this.numeroDeBandejas = numeroDeBandejas;
    }


    @Override
    public double calcularCosteUso(int minutos) {
        return 0.12;
    }
}
