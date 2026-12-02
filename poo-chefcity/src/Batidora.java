public class Batidora extends Utensilio{
    private int numeroDeVelocidades;

    public Batidora(int numeroDeVelocidades,String id, int capacidad){
        super(id, capacidad);
        this.numeroDeVelocidades = numeroDeVelocidades;
    }

    @Override
    public double calcularCosteUso(int minutos) {
        return 0.06;
    }
}
