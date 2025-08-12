import java.util.Scanner;

public class Ejercicio2 {
	public static void main(String[] args) {
		Scanner ejer = new Scanner(System.in);
		System.out.print("Por favor ingresa un número entero: ");
		Integer numero = ejer.nextInt();
		Integer contador = 0;
		if (numero == 0) {
			contador = 1;
		} else {
			while (numero > 0) {
				numero = numero / 10;
				contador++;
			}
		}
		System.out.println("El número tiene " + contador + " dígitos.");
		ejer.close();
	}
}