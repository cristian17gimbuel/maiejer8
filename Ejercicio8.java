import java.util.Scanner;

public class Ejercicio8 {
	public static void main(String[] args) {
		Scanner ejer = new Scanner(System.in);
		Integer pares = 0;
		Integer impares = 0;
		System.out.println("Por favor ingresa 10 numeros enteros:");
		for (Integer i = 1; i <= 10; i++) {
			System.out.print("Número " + i + ": ");
			Integer numero = ejer.nextInt();
			if (numero % 2 == 0) {
				pares++;
			} else {
				impares++;
			}
		}
		System.out.println("números pares: " + pares);
		System.out.println("números impares: " + impares);
		ejer.close();
	}
}