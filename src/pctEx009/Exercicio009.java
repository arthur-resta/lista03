package pctEx009;

import java.util.Scanner;

public class Exercicio009 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2, num3;

        System.out.println("Digite o primeiro lado:");
        num1 = sc.nextInt();

        System.out.println("Digite o segundo lado:");
        num2 = sc.nextInt();

        System.out.println("Digite o terceiro lado:");
        num3 = sc.nextInt();

        
        if (num1 == num2 && num2 == num3) {
            System.out.println("Triângulo Equilátero");
        } else if (num1 == num2 || num1 == num3 || num2 == num3) {
            System.out.println("Triângulo Isósceles");
        } else {
            System.out.println("Triângulo Escaleno");
        }

        sc.close();
    }
}