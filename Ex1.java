package Exception;

import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
	int a, b, c;
	Scanner ler = new Scanner(System.in);
	a = 10;
	System.out.println("Digite um numero");
	b = ler.nextInt();
	try {
	c= a/b;
	System.out.println("Valor de C:" + c);
	} catch (Exception erro) {
		System.out.println("Não existe divisão por zero");
	}
	}

}
