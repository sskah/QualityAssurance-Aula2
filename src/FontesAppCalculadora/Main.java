/* package FontesAppCalculadora;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		CalculadoraAritmetica calculadora = new CalculadoraAritmetica();
		
		
		while(true) {
			System.out.println("Insira os valores para serem calculados");
			int valor1 = sc.nextInt();
			int valor2 = sc.nextInt();
			
			System.out.println("Escolha uma opção: 1 soma, 2 subtrair, 3 multiplicar, 4 dividir");
			int op = sc.nextInt();
			
			switch(op) {
				case 1:
					System.out.println(calculadora.somar(valor1, valor2)); 
					break;
				case 2:
					System.out.println(calculadora.subtrair(valor1, valor2)); 
					break;
				case 3:
					System.out.println(calculadora.multiplicar(valor1, valor2)); 
					break;
				case 4:
					System.out.println(calculadora.dividir(valor1, valor2)); 
					break;
				default:
					System.out.println("Tente novamente");
					break;
			} 
			
			
		} 

	}

} 
*/
