import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        int num = lector.nextInt();
        System.out.println("ingrese un segundo numero: ");
        int num2 = lector.nextInt();
        int res = 0;
        for (int i = 0; i < num2; i++) {
            res = res + num;
            System.out.println(res);
        }
    }
}
