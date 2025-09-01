import java.util.Scanner;
public class MayordeTres {
    public static int mayorDeDos(int a, int b) {
    if (a > b) {
        return a;
    } else {
        return b;
    }
}
    public static int mayorDeTres(int a, int b, int c) {
    if (c> mayorDeDos(a, b)){
        return c;
    } else {
        return mayorDeDos(a, b);
    }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();

        System.out.print("Ingrese el tercer número: ");
        int num3 = scanner.nextInt();

        int mayor = mayorDeTres(num1, num2, num3);

        System.out.println("El mayor es: " + mayor);

        scanner.close();
    }

}
