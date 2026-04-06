package pctEx08;

import java.util.Scanner;

public class Exercicio08 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String login;
    String senha;

    System.out.println("Digite seu login");
    login = sc.nextLine();

    System.out.println("Digite sua senha");
    senha = sc.nextLine();

    if (login.equals("admin") && senha.equals("123")) {
      System.out.println("acesso permitido");
    } else {
      System.out.println("acesso negado");
    }
    sc.close();
  }
}