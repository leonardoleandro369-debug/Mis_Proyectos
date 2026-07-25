import java.util.Scanner;
public class exercise23 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            String[] productos = new String[4];
            double[] precios = new double[4];
            int[] cantidad = new int[4];
            double[] promedio = new double[4];
            for (int i = 0; i < 4; i++) {
                System.out.println("nombre de los productos:");
                productos[i] = lector.nextLine();
            }
            for (int i = 0; i < 4; i++) {
                System.out.println("precios de los productos:");
                precios[i] = lector.nextDouble();
            }
            for (int i = 0; i < 4; i++) {
                System.out.println("cantidad de productos:");
                cantidad[i] = lector.nextInt();
            }
            for (int i = 0; i < 4; i++) {
                System.out.println("PROMEDIO: ");
                promedio[i] = precios[i] * cantidad[i];
            }
            String separador = String.format("%44s", "").replace(" ", "-");
            System.out.printf("\n%1$s\nBOLETA DE VENTA\n%1$s\n", separador);

            for (int i = 0; i < productos.length; i++) {
                System.out.printf("%-10s%-24s%10s\n", productos[i], precios[i], cantidad[i], promedio[i]);
            }
            System.out.println(separador);
        }
    }
}
