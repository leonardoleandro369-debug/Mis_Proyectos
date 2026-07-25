import java.util.Scanner;
public class condicional6 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero entero: ");
        int num1 = lector.nextInt();
        if (num1%2 == 0) {
            System.out.println("el numero es par");
        } else {
            if (num1%2 != 0) {
                System.out.println("el numero es impar");
                lector.close();
            }
        }
    }
}
