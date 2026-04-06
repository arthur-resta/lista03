package pctEx05;

import java.util.Scanner;

public class Exercicio05 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Digite um número (1 a 7):");
        num = sc.nextInt();

        if (num >= 1 && num <= 5) {
            System.out.println("Dia útil");
        } else if (num == 6 || num == 7) {
            System.out.println("Fim de semana");
        } else {
            System.out.println("Número inválido");
        }

        sc.close();
    }
}
