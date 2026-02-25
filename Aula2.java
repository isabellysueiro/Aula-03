package aulaJPA.aula03;

import java.util.Scanner;

public class Aula2 {

	public static void main(String[] args) {
		
		
		        //Declaração das variáveis
		        double valorLitro, distanciaTotal, consumoMedio;
		        double litrosGastos, custoTotal;

		        Scanner ler = new Scanner(System.in);

		        // Entrada
		        System.out.println("Digite o valor do litro da gasolina:");
		        valorLitro = ler.nextDouble();

		        System.out.println("Digite a distância total percorrida (km):");
		        distanciaTotal = ler.nextDouble();

		        System.out.println("Digite o consumo médio do veículo (km por litro):");
		        consumoMedio = ler.nextDouble();

		        // Processamento
		        litrosGastos = distanciaTotal / consumoMedio;
		        custoTotal = litrosGastos * valorLitro;

		        // Saída
		        System.out.println("Quantidade total de litros gastos: "+ litrosGastos);
		        System.out.println("Custo total com combustível: " + custoTotal);

		        ler.close();
		    }


}


