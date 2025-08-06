package Exception;

import java.util.Scanner;

public class Desafio1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int a=0, b=0;
		
		try {
		System.out.println("Digite o primeiro valor: ");
		a = ler.nextInt();
		System.out.println("Digitie o segundo valor: ");
		b = ler.nextInt();
		
		System.out.println("Resultados");
		System.out.println("Soma: " + (a+b));
		System.out.println("Subtraação: " + (a-b));
		System.out.println("Multiplicação: " + (a*b));
		} catch (Exception erro) {
			System.out.println("Erro, é permitido apenas numeros.");
			System.exit(0);
		}
		
		try {
		System.out.println("Divisão inteira: " + (a%b));
		System.out.println("Divisão exata: " + ((double)a / b));
		}catch (Exception erro) {
			System.out.println("Não se pode dividir numero com 0");
		}
		
}
}