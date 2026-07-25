import java.util.Arrays;
import java.util.Scanner;

public class exercise24 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            int opciones;
            double[] precio = new double[3];
            int[] cantidad = new int[3];
            for (int i = 0; i < 3; i++) {
                System.out.println("precio de productos:");
                precio[i] = lector.nextDouble();
            }
            for (int i = 0; i < 3; i++) {
                System.out.println("cantida de productos:");
                cantidad[i] = lector.nextInt();
            }
            String menu = """
                    Arreglo parcial o total:
                    1.- Total
                    2.- Parcial
                    3.- Salir: """;
                    do {
                        System.out.println(menu);
                        opciones = lector.nextInt();
                        if (opciones == 1) {
                            double[] copia = Arrays.copyOf(precio, precio.length);
                            System.out.println("original: " + Arrays.toString(precio));
                            System.out.println("copia: " + Arrays.toString(copia));
                            int[] copia2 = Arrays.copyOf(cantidad, cantidad.length);
                            System.out.println("original: " + Arrays.toString(cantidad));
                            System.out.println("copia: " + Arrays.toString(copia2));
                        } else {
                            if (opciones == 2) {
                                double[] copiaParcial = Arrays.copyOfRange(precio, 1, 2);
                                System.out.println("original: " + Arrays.toString(precio));
                                System.out.println("copia parcial: " + Arrays.toString(copiaParcial));
                                int[] copiaParcial2 = Arrays.copyOfRange(cantidad, 1, 2);
                                System.out.println("original: " + Arrays.toString(cantidad));
                                System.out.println("copia parcial: " + Arrays.toString(copiaParcial2));
                            }
                        }
                    } while (opciones != 3);
        }
        }
    }
