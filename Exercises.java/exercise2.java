import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        int num = lector.nextInt();
        System.out.println("ingrese el numero potencia: ");
        int pot = lector.nextInt();
        int res = 1;
        for (int i = 1; i < pot; i++) {
            res *= num;
            System.out.println(num + " ^ " + i  + " = " + res);
        }
    }
}
