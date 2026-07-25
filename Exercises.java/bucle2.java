import java.util.Scanner;
public class bucle2 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int num;
        int total = 0;
        do {
            System.out.println("ingresar un numero aleatorio: ");
            num = lector.nextInt();
            total = total + num;
        } while (num != 0);
            System.out.println("la suma total es: " + total);
        }
    }
