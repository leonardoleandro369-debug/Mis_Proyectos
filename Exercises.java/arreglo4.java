public class arreglo4 {
    public static void main(String[] args) {
        int[] fibonacci = {1, 1, 2, 3, 5, 8};
        int[] copia = new int[6];
        System.arraycopy(fibonacci, 0, copia, 0, fibonacci.length);
        for (int valor :copia) {
            System.out.print(valor + " ");
        }
    }
}
