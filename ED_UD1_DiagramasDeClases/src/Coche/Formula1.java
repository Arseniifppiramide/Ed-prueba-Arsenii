package Coche;

public class Formula1 extends Vehiculo {
    double coste;

    protected Formula1(String matricula,double coste) {
        super(matricula);
        this.coste=coste;
    }



    public double calcularCosteKm(){
        return coste;
    }

    @Override
    public String toString() {
        return "Formula1{" +
                "coste=" + coste +
                '}';
    }
}
