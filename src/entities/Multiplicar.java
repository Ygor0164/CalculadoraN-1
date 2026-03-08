package entities;

public class Multiplicar extends Calculadora{
    public Multiplicar(double num1, double num2){
        super(num1, num2);
    }

    public void multiplicar(double num1, double num2){
        this.total = num1 * num2;
        System.out.println("Total: " + this.total);
    }
}
