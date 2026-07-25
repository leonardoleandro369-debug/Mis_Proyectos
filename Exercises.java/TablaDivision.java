import java.util.Scanner;
public class TablaDivision {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingresar un numero aleatorio: ");
        int num1 = lector.nextInt();
        int num2 = 1;
        int res = 0;
        while (num2 <= 12 && res %2 == 0) {
            System.out.println(num1 + " / " + num2 + " = " + res);
            num2 = num2 + 1;
            res = num1 / num2;
        }
    }
}
