package pctEx006;

import java.util.Scanner;

public class Exeracicio006 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Scanner sc = new Scanner (System.in);
		
		
		System.out.println("Digite o seu IMC");
		int num1= sc.nextInt();
		
		
		if (num1 < 18) {
		System.out.println("Voçê esta Magro");
		}else if (num1 >=18 && num1 <=25){
			System.out.println("Voçê esta normal");
		}else {
			System.out.println("Voçê esta acima do peso");
			}
		}
	}

