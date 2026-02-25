package aulaJPA.aula03;

import java.util.Scanner;

public class Conversor {

	private static final int Fahrenheit = 0;

	public static void main(String[] args) {
		
		double fahrenheit, celsius;

		Scanner ler = new Scanner(System.in);

		// Entrada
		System.out.println("Digite a temperatura em Fahrenheit:");
		fahrenheit = ler.nextDouble();

		// Processamento
		celsius = ((Fahrenheit - 32) * 5) / 9;

		// Saída
		System.out.println("Temperatura em Celsius:" + celsius);

		ler.close();
	}

}
