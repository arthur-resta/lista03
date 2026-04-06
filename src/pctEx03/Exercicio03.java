package pctEx03;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		double saldomedio;
		double credito = 0; 
		
		System.out.println("Digite o saldo medio durante o ano");
		saldomedio = scanner.nextDouble();
		
		 if (saldomedio <= 500) {
	            credito = 0;
	        } else if (saldomedio <= 1000) {
	            credito = saldomedio * 0.30;
	        } else if (saldomedio <= 3000) {
	            credito = saldomedio * 0.40;
	        } else {
	            credito = saldomedio * 0.50;
	        } 
		 System.out.println("Saldo médio: R$ " + saldomedio);
	        System.out.println("Valor do crédito: R$ " + credito);

	} 
}
