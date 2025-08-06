package Exception;

import java.util.Scanner;

public class Desafio3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		double x=0;
		try {
		System.out.println("Digite uma nota: ");
		x = ler.nextDouble();
		} catch (Exception erro) {
			System.out.println("Erro, é permitido apenas numeros.");
			System.exit(0);
		}
		
		if ( x >=6) {
			System.out.println("Aprovadp");
		}
		else if (x>6 && x>=4) {
			System.out.println("Exame");
		}
		else {
			System.out.println("Reprovado");
		}

	}
		
	}
