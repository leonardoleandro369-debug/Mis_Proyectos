import java.util.Scanner;
public class medianumero {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("introducir un numero limite: ");
        int num = lector.nextInt();
        System.out.println("lista de numeros: ");
        for (int i = 1; i <= num; i ++) {
            System.out.println(i);
        }
    }
}
