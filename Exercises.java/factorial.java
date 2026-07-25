import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        int num = lector.nextInt();
        int fact = 1;
        for (int i = num; i > 0; i--) {
            System.out.println("factorial de: " + num + "! " + "= " + fact);
            fact = fact * i;
        }
    }
}
