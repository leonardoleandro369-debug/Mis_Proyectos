import java.util.Scanner;
public class adivinanza {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ahora ingrese N: ");
        int n = lector.nextInt();
        System.out.println("introduce numero: ");
        int num = lector.nextInt();
        while (num != n) {
            if (num > n) {
                System.out.println("menor");
            } else {
                System.out.println("mayor");
            }
            System.out.println("introduce numero: ");
            num = lector.nextInt();
        }
        System.out.println("acertaste");
    }
}
