import java.util.Scanner;
public class SumaTotal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int suma = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.println("ingrese 5 numeros: ");
            int num = lector.nextInt();
            suma = suma + num;
        }
        System.out.println("la suma total de numeros es: " + suma);
    }
}
