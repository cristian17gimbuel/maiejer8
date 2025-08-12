import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner ejer = new Scanner(System.in);
        System.out.print("Ingresa un número N: ");
        Integer numero = ejer.nextInt();
        System.out.println("Múltiplos de 3 desde 1 hasta " + numero + ":");
        for (Integer i = 3; i <= numero; i += 3) {
            System.out.print(i + " ");
        }
        ejer.close();
    }
}