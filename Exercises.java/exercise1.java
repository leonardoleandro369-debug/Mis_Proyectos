import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero limite: ");
        int num = lector.nextInt();
        int res = 0;
        for (int i = 1; i <= num; i++) {
            res = res + (i * i);
            System.out.println(res);
        }
    }
}
