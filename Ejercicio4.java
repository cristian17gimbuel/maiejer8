import java.util.Scanner;

public class Ejercicio4 {
	public static void main(String[] args) {
		Scanner ejer = new Scanner(System.in);
		System.out.print("Por favor ingresa un numero entero mayor o igual a 10: ");
		int numer = ejer.nextInt();
		int orig = numer;
		int inver = 0;
		while (numer > 0) {
			int digito = numer % 10;
			inver = inver * 10 + digito;
			numer /= 10;
		}
		System.out.println("Número invertido de " + orig + " es: " + inver);
		ejer.close();
	}
}