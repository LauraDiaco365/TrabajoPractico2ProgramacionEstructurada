import java.util.Scanner;
public class ValidacionNota {
    
    public static void main(String[] args) {
        int nota = pedirNotaValida();
        System.out.println("Su nota: " + nota + " ha sido guardada correctamente!");
    }

    public static int pedirNotaValida() {
        Scanner scanner = new Scanner(System.in);
        int nota;

        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = scanner.nextInt();

            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }

        } while (nota < 0 || nota > 10);

        return nota; // Devuelve la nota válida al main
    }
}

