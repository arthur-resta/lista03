package pctEx01;

import java.util.Scanner;

public class Exerciocio01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Exercício 1: Divisibilidade ---");
        System.out.print("Informe um número inteiro: ");
        int numero = sc.nextInt();

        if (numero % 10 == 0) {
            System.out.println(numero + " é divisível por 10");
        }
        if (numero % 5 == 0) {
            System.out.println(numero + " é divisível por 5");
        }
        if (numero % 2 == 0) {
            System.out.println(numero + " é divisível por 2");
        }

        if (numero % 10 != 0 && numero % 5 != 0 && numero % 2 != 0) {
            System.out.println(numero + " não é divisível por 10, 5 ou 2");
        }

        sc.close();
    }
}