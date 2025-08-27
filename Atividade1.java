package Aula2;

import java.util.Scanner;
import java.util.ArrayList;

public class Atividade1 {
public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<> (4);
		
		int numero = 0;
		int soma = 0;
		
		for(int i = 0; i <= 4; i++) {
			System.out.println("Digite um número inteiro: ");
			numero = ler.nextInt();
			
			soma += numero;
			numeros.add(numero);
		}
		
	System.out.println("A soma dos números inteiros é " + soma);
	
	ler.close();
		
	}

}
	
	

