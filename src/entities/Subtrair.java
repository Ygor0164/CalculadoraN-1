package entities;

public class Subtrair extends Calculadora{
    public Subtrair(double num1, double num2){
        super(num1, num2);
    }

    public void subtrair(double num1, double num2){
        this.total = num1 - num2;
        System.out.println("Total: " + this.total);
    }



}
