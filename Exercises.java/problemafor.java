import java.util.Scanner;

public class problemafor {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero cualquiera: ");
        int num = lector.nextInt();
        for (int i = num; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
