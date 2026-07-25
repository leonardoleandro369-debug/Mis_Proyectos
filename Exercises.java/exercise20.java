import java.util.Scanner;
public class exercise20 {
    public static void main(String[] args) {
        try (//ingrese 5 numeros y luego leerlos de reversa
        Scanner lector = new Scanner(System.in)) {
            int num[] = new int[5];
            for (int i = 0; i < 5; i++) {
                System.out.println("ingrese 5 numeros: ");
                num[i] = lector.nextInt();
            }
            System.out.println("lista de los numeros al reves:");
            for (int i = 4; i < 5; i-=1) {
                System.out.println(num[i]);
            }
        }
    }
}
