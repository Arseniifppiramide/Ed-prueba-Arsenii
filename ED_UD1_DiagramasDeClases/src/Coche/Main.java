package Coche;

public class Main {

    static void main(String[] args) {
        Vehiculo formula1 = new Formula1("FGH123",1000);
        Vehiculo moto1 = new Moto("123",1);
        Vehiculo formula2 = new Formula1("9876543",4567);
        System.out.println(formula1);
        System.out.println(moto1);
        System.out.println(formula2);
    }
}
