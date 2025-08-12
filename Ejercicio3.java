import java.util.Scanner;

public class Ejercicio3 {
	public static void main(String[] args) {
		Scanner ejer = new Scanner(System.in);
		System.out.print("Por favor ingresa un número entero: ");
		Integer num = ejer.nextInt();
		Integer suma = 0;
		while (num > 0) {
			Integer digito = num % 10;
			suma += digito;
			num /= 10;
		}
		System.out.println("La suma de los dígitos es: " + suma);
		ejer.close();
	}
}