package pctEx04;

import java.util.Scanner;

public class Exercicio04 {

    public static void main(String[] args) {
        
        Scanner receba = new Scanner(System.in);
        
        int option;
        int quantidade;
        int calprato = 0;
        int calsobremesa = 0; 
        int calbebida = 0;
        int totaldecalorias;

        // PRATO
        System.out.println("Prato");
        System.out.println("1- Vegetariano");
        System.out.println("2- Peixe");
        System.out.println("3- Frango");
        System.out.println("4- Carne");
        System.out.println("Escolha a opção");

        option = receba.nextInt();
        System.out.println("Digite a quantidade:");
        quantidade = receba.nextInt();

        switch(option) {
            case 1: calprato = 180 * quantidade; break;
            case 2: calprato = 230 * quantidade; break;
            case 3: calprato = 250 * quantidade; break;
            case 4: calprato = 350 * quantidade; break;
            default: System.out.println("Opção inválida");
        }

        // SOBREMESA
        System.out.println("\nSobremesa");
        System.out.println("1- Abacaxi");
        System.out.println("2- Sorvete diet");
        System.out.println("3- Mousse diet");
        System.out.println("4- Mousse de chocolate");
        System.out.println("Escolha a opção");

        option = receba.nextInt();
        System.out.println("Digite a quantidade:");
        quantidade = receba.nextInt();

        switch(option) {
            case 1: calsobremesa = 75 * quantidade; break;
            case 2: calsobremesa = 110 * quantidade; break;
            case 3: calsobremesa = 170 * quantidade; break;
            case 4: calsobremesa = 200 * quantidade; break;
            default: System.out.println("Opção inválida");
        }

        // BEBIDA
        System.out.println("\nBebidas");
        System.out.println("1- Chá");
        System.out.println("2- Suco de laranja");
        System.out.println("3- Suco de melão");
        System.out.println("4- Refrigerante diet");
        System.out.println("Escolha a opção");

        option = receba.nextInt();
        System.out.println("Digite a quantidade:");
        quantidade = receba.nextInt();

        switch(option) {
            case 1: calbebida = 20 * quantidade; break;
            case 2: calbebida = 70 * quantidade; break;
            case 3: calbebida = 100 * quantidade; break;
            case 4: calbebida = 65 * quantidade; break;
            default: System.out.println("Opção inválida");
        }

        // TOTAL
        totaldecalorias = calprato + calsobremesa + calbebida;

        System.out.println("\nTotal de calorias da sua refeição: " + totaldecalorias + " cal");

        receba.close();
    }
}