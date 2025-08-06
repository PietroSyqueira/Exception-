package Exception;

import java.util.ArrayList;

public class Desafio2 {

	public static void main(String[] args) {
		ArrayList<String> nomes = new ArrayList<>();
		
		
		nomes.add("Alice");
		nomes.add("bob");
		nomes.add("Charlie");
		try {
		System.out.println("Nomes: " + nomes.get(5));
		
		} catch (Exception erro) {
			System.out.println("Erro, tem apenas 3 nomes.");
		}
	}

}
