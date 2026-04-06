package pctEx008;

import java.util.Scanner;

public class Exercicio008 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.print("Informe um número inteiro: ");
        int numero = sc.nextInt();

        if (numero % 3 == 0) {
            System.out.println(numero + " é divisível por 3");
        }
        if (numero % 5 == 0) {
            System.out.println(numero + " é divisível por 5");
        }
       
        if ( numero % 5 != 0 && numero % 3 != 0) {
            System.out.println(numero + " não é divisível por 5 ou 3");
        }

        sc.close();
    }
}