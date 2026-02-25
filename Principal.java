package aulaJPA.aula03;

import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {
		System.out.println();
		String nomeVariavel;
		int valorInteiro1, valorInteiro2, total;
		final double valorConstante = 3.14;

		nomeVariavel = "Isabelly";

		// Entrada
		Scanner ler = new Scanner(System.in);

		System.out.println("Digite o primeiro valor:");
		valorInteiro1 = ler.nextInt();

		System.out.println("Digite o segundo valor:");
		valorInteiro2 = ler.nextInt();

		// Processamento
		total = valorInteiro1 + valorInteiro2;

		// Saída
		System.out.println("Olá mundo! " + total);
		ler.close();

	}
}
