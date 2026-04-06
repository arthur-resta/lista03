package pctEx07;

import java.util.Scanner;

public class Exercicio07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int compra;
		double desconto;
		double valorfinal;
		
		
		System.out.println("informe o valor da compra");
		compra = sc.nextInt();
		
		if (compra > 100) {
			desconto = compra*0.10;
			valorfinal = compra - desconto;
			System.out.println("Voçe recebeu desconto de 10%");
		}else{	
			desconto = 0;
			valorfinal = compra;
			
			System.out.println("sem desconto");	
		
		}
			System.out.println("Valor final da sua compra foi de:" + valorfinal);
		}
	}
	