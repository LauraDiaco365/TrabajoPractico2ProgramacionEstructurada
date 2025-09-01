import java.util.Scanner;
public class CalculadoraDescuentos {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el precio del producto: ");
        double precioOriginal = scanner.nextDouble();

        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String categoria = scanner.next().toUpperCase();

        double descuento = 0;

        switch (categoria) {
            case "A":
                descuento = descuentoA(precioOriginal);
                break;
            case "B":
                descuento = descuentoB(precioOriginal);
                break;
            case "C":
                descuento = descuentoC(precioOriginal);
                break;
            default:
                System.out.println("Categoría inválida. Debe ser A, B o C.");
                return; 
        }

        double precioFinal = precioOriginal - descuento;

        System.out.println("Precio original: " + precioOriginal);
        System.out.println("Descuento aplicado: " + (int)(descuento * 100 / precioOriginal) + "%");
        System.out.println("Precio final: " + precioFinal);
    }

    public static double descuentoA(double precio) {
        return precio * 0.10;
    }

    public static double descuentoB(double precio) {
        return precio * 0.15;
    }

    public static double descuentoC(double precio) {
        return precio * 0.20;
    }
}

