import java.util.Scanner;
public class condicional10 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int num1, num2;
        String opera;
        System.out.println("ingrese el primer numero: ");
        num1 = lector.nextInt();
        System.out.println("ingrese el segundo numero: ");
        num2 = lector.nextInt();
        System.out.println("seleccione la operacion: ");
        opera = lector.next();
        if (opera.equals("suma") || (opera.equals("resta"))) {
            if (opera.equals("suma")) {
                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
            } else {
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
            }
        } else {
            System.out.println("operacion NO valida!");
            lector.close();
        }
    }
}
