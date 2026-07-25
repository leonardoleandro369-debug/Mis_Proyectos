import java.util.Scanner;

public class cuadrados {
    public static void main(String[] args) {
        System.out.println("ingresar un numero positivo: ");
        try (Scanner lector = new Scanner(System.in)) {
            int num = lector.nextInt();
            int num2 = 2;
            while (num < 0) {
                System.out.println("ingresar solo numeros positivos: ");
                num = lector.nextInt();
            }
                while (num >= 0 && num2 == 2) {
                double res = Math.pow(num, num2);
                System.out.println("su cuadrado es: " + num + " ^ " + num2 + " = " + res);
                num2 = num2 + 1;
            }
        }
    }
}
