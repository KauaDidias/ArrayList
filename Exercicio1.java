package aula2;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio1 {	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<>();
		int soma = 0;
		
		System.out.println("Quantos números deseja adicionar?");
		int resposta = scanner.nextInt();
		
		for (int i = 0; i < resposta; i++) {
			System.out.println("Informe o " + (i+1) + "º" + " número");
			numeros.add(scanner.nextInt());
			soma += numeros.get(i);
		}
		System.out.println(soma);
		scanner.close();
	}
}
