import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        double[] temperaturas = {14.5, 38.1, 18.2, 25.3, 22.0, 28.5, 17.9};
        InsertionSort orden = new InsertionSort();

        System.out.println("Arreglo original: ");
        System.out.println(Arrays.toString(temperaturas));

        System.out.println("Arreglo ordenado: ");
        orden.sort(temperaturas);
        System.out.println(Arrays.toString(temperaturas));

        double minimo = temperaturas[0];
        double maximo = temperaturas[temperaturas.length - 1];
        double rango = maximo - minimo;

        System.out.println("La temperatura mas baja es: " + minimo);
        System.out.println("La temperatura mas alta es: " + maximo);
        System.out.println("El rango es: " + rango);

        System.out.println("Las 3 temperaturas más bajas son:");
        for (int i = 0; i < 3; i++) {
            System.out.println(temperaturas[i]);
        }

        System.out.println("Las 3 temperaturas más altas son:");
        for (int i = temperaturas.length - 3; i < temperaturas.length; i++) {
            System.out.println(temperaturas[i]);
        }

    }
}
