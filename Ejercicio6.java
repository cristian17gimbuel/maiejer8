import java.util.Scanner;

public class Ejercicio6 {
	public static void main(String[] args) {
		Scanner ejer = new Scanner(System.in);
		System.out.print("Por favor ingrese un numero entero : ");
		Integer numero = ejer.nextInt();
		if (numero <= 0) {
			System.out.println("El número debe ser mayor que 0.");
			return;
		}
		Integer suma = 0;
		for (Integer i = 1; i <= numero / 2; i++) {
			if (numero % i == 0) {
				suma += i;
			}
		}
		if (suma == numero) {
			System.out.println(numero + " numero perfecto.");
		} else {
			System.out.println(numero + " numero perfecto.");
		}
		ejer.close();
	}
}