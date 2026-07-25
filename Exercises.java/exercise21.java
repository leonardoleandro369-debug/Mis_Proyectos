import java.util.Scanner;

public class exercise21 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            int sum = 0;
            int num[] = new int[10];
            for (int i = 0; i < 10; i++) {
                System.out.println("ingrese 10 numeros:");
                num[i] = lector.nextInt();
                System.out.println("ingrese su edad: ");
                num[i] = lector.nextInt();
            }
            System.out.println("suma total de los numeros ingresados: ");
            for (int i = 0; i < 10; i++) {
                sum = sum + num[i];
            }
            System.out.println(sum);
        }
    }
}
