import java.util.Scanner;

public class DescuentoEspecial {

    // Variable global 
    static double DESCUENTO_ESPECIAL = 0.10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar precio al usuario
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();

        // Calcular y mostrar el descuento
        calcularDescuentoEspecial(precio);
    }

    // Método que calcula y muestra el descuento especial
    public static void calcularDescuentoEspecial(double precio) {
        // Variable local
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;

        // Mostrar resultados
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
}

