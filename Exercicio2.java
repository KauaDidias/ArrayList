package aula2;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercicio2 {	
	public static void main(String[] args) {
		ArrayList<Integer> numeros = new ArrayList<>();
		ArrayList<Integer> pares = new ArrayList<>();
		int resposta;
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Quantos números deseja adicionar?");
		resposta = scanner.nextInt();
		
		for (int i = 0; i < resposta; i++) {
			System.out.println("Informe o " + (i+1) + "º" + " número");
			numeros.add(scanner.nextInt());
			if (numeros.get(i) % 2 == 0) {
				pares.add(numeros.get(i));
			}
		}
		System.out.println("Os números pares são: ");
		for (int i = 0; i < pares.size(); i++) {
			System.out.println(pares.get(i));
		}
		scanner.close();
	}
}
