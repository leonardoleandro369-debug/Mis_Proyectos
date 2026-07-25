import java.util.Scanner;
public class bucles1 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingresar un numero para saber su tabla de multiplicar: ");
        int num = lector.nextInt();
        int num2 = 0;
        int res = 0;
        while (num2 <= 12) {
            System.out.println(num + " x " + num2 + " = " + res);
            num2 = num2 + 1;
            res = num * num2;
        }
    }
}
