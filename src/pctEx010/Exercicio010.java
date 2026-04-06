package pctEx010;

import java.util.Scanner;

public class Exercicio010 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double valorUnitario;
        int quantidade;
        double ipi;
        double totalSemImposto;
        double totalComImposto;

       
        System.out.println("Digite o valor unitário do produto:");
        valorUnitario = sc.nextDouble();

        System.out.println("Digite a quantidade:");
        quantidade = sc.nextInt();

        System.out.println("Digite o percentual de IPI (%):");
        ipi = sc.nextDouble();

        
        totalSemImposto = valorUnitario * quantidade;
        totalComImposto = totalSemImposto + (totalSemImposto * ipi / 100);

       
        System.out.println("Total sem imposto: R$ " + totalSemImposto);
        System.out.println("Total com IPI: R$ " + totalComImposto);

        sc.close();
    }
}