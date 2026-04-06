package pctEx09;

import java.util.Scanner;

public class Exercicio09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        int num;

	        System.out.println("Digite um número (:");
	        num = sc.nextInt();
 
	        if (num >=10 && num <=50) {
	            System.out.println("Dentro do intervalo");
	        } else {
	            System.out.println("fora do intervalo");
	        }

	        sc.close();
	    
	}
}
