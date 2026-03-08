package entities;

public class Soma extends Calculadora{
    public Soma(double num1, double num2){
        super(num1, num2);
    }

    public void somar(double num1, double num2){
        this.total = num1 + num2;
        System.out.println("Total: " + this.total);
    }


}
