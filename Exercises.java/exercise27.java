import java.util.Scanner;

public class exercise27 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int[] numeros = new int[5];
        System.out.println("ingrese 5 numeros: ");
        numeros[4] = lector.nextInt();
        numeros[3] = lector.nextInt();
        numeros[2] = lector.nextInt();
        numeros[1] = lector.nextInt();
        numeros[0] = lector.nextInt();
        System.out.println(numeros[0] + "," + numeros[1] + "," + numeros[2] + "," + numeros[3] + "," + numeros[4]);
    }
}
