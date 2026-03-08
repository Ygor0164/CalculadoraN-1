package application;
import entities.Calculadora;
import entities.Multiplicar;
import entities.Soma;
import entities.Subtrair;

import java.util.Scanner;

public class Program {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double num1;
        double num2;
        int opcao = -1;
        System.out.println("Digite o primeiro numero: ");
        num1 = sc.nextDouble();
        System.out.println("Digite o segundo numero: ");
        num2 = sc.nextDouble();
        Calculadora cal = new Calculadora(num1 , num2);

        do {
            System.out.println("----------OPERACOES----------");
            System.out.println("1. Somar");
            System.out.println("2. Subtrair");
            System.out.println("3. Multiplicar");
            System.out.println("0. Sair");
            System.out.println("-----------------------------");
            opcao = sc.nextInt();
            switch (opcao) {
                case 1: {
                    Soma s = new Soma(num1, num2);
                    s.somar(num1, num2);
                }
                break;
                case 2: {
                    Subtrair sub = new Subtrair(num1, num2);
                }
                break;
                case 3: {
                    Multiplicar m = new Multiplicar(num1, num2);
                    m.multiplicar(num1, num2);
                }
                break;
                case 0:{
                    opcao = 0;
                    System.out.println("Nenhuma opcao foi selecionada");
                }
                break;
                default:{
                    System.out.println("Opcao invalida");
                }

            }

        }while (opcao != 0);







    }

}
