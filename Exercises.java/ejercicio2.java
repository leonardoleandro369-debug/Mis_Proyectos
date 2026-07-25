import java.util.Scanner;
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("1er numero: ");
        int num1 = lector.nextInt();
        System.out.println("2do numero: ");
        int num2 = lector.nextInt();
        System.out.println("3er numero: ");
        int num3 = lector.nextInt();
        if (num1 < num2 && num1 < num3) {
            System.out.println("el numero menor es: " + num1);
        } else {
            if (num2 < num1 && num2 < num3) {
                System.out.println("el numero menor es: " + num2);
            } else {
                if (num3 < num1 && num3 < num2) {
                    System.out.println("el numero menor es: " + num3);
                    lector.close();
                }
            }
        }
    }
}
