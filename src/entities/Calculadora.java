package entities;

public class Calculadora {
    double num1;
    double num2;
    double total = 0;

    public Calculadora(double num1, double num2) {
        this.setNum1(num1);
        this.setNum2(num2);
    }

    @Override
    public String toString() {
        return "Calculadora{" +
                "num1=" + num1 +
                ", num2=" + num2 +
                ", total=" + total +
                '}';
    }

    public void calculadoraDados(){
        System.out.println("-----");
        System.out.println(toString());
        System.out.println("-----");
    }

    public double getNum1() {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public double getTotal() {
        return total;
    }
}
