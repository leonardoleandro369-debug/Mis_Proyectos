public class arreglo3 {
    public static void main(String[] args) {
        int[] numeros = {20, 17, 14, 10, 15};
        int total = 0;
        float promedio;
        for (int i = 0; i < numeros.length; i++) {
            total += numeros[i];
        }
        promedio = (float) total / numeros.length;
        System.out.printf("Total: %d\nPromedio: %f", total, promedio);
    }
}
