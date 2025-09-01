public class RecursividadArrayPrecios {

    public static void main(String[] args) {
     
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        mostrarPrecios(precios, 0);

        precios[2] = 129.99;

        System.out.println("Precios modificados:");
        mostrarPrecios(precios, 0);
    }

    // Función recursiva para mostrar precios
    public static void mostrarPrecios(double[] array, int i) {
        if (i >= array.length) return; 
        System.out.println("Precio: $" + array[i]);
        mostrarPrecios(array, i + 1); 
    }
}

