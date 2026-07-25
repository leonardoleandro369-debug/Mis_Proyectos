import java.util.Scanner;

public class prueba {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingresar un numero: ");
        int num = lector.nextInt();
        for (int i = 0; i < 10; i++) {
            num += 1;
            System.out.println(num);
        }
    }
}
