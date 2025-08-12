import java.util.Scanner;

public class Ejercicio7 {
	public static void main(String[] args) {
		Scanner ejer = new Scanner(System.in);
		System.out.print("Ingresa cuantos terminos desas ver:  ");
		Integer numero = ejer.nextInt();

		if (numero <= 0) {
			System.out.println("Por favor ingrese un numero mayor a 0 :");
			return;
		}
		Integer a = 0;
		Integer b = 1;
		System.out.println("Los primeros " + numero + " terminos de la serie son:");
		for (Integer i = 0; i < numero; i++) {
			System.out.print(a + " ");
			Integer res = a + b;
			a = b;
			b = res;
		}
		ejer.close();
	}
}