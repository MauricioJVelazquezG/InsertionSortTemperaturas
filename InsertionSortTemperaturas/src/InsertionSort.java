public class InsertionSort {
    public static void sort(double[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            double clave = arreglo[i];
            int j = i - 1;
            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = clave;
        }
    }
}
