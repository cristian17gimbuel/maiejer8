import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner primo = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        Integer num = primo.nextInt();
        Boolean esPrimo = true;
        for(Integer i=2; i<num;i++) {
            if (num % i == 0) {
                esPrimo = false;
            }
        } 

        if(esPrimo) {
            System.out.println(num + " es primo");
        } else {
            System.out.println(num + " no es primo");
        }
        primo.close();
    }
}