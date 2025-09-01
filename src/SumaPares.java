import java.util.Scanner;

public class SumaPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero = -1; // valor inicial distinto de 0
        int suma = 0;
        int contadorPares = 0;

        while (numero != 0) {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = scanner.nextInt();

            if (numero % 2 == 0 && numero != 0) {
                suma += numero;
                contadorPares++;
            }
        }

        System.out.println("Ingresaste " + contadorPares + " número(s) par(es).");
        System.out.println("La suma de los números pares es: " + suma);
    }
}


