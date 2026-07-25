import java.util.Scanner;

public class exercise11 {
    public static void main(String[] args) {
        System.out.println("ingrese un numero limite:");
        Scanner lector = new Scanner(System.in);
        int num = lector.nextInt();
        int cont = 0;
        int cont2 = 1;
        for (int i = 0; i <= num; i++) {
            System.out.println(cont + "");
            int next = cont + cont2;
            cont = cont2;
            cont2 = next;
        }
    }
}
