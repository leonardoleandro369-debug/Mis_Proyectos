import java.util.Scanner;

public class arreglo2 {
    public static void main(String[] args) {
        int [] array = new int[10];
        Scanner lector = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            System.out.println("ingrese un numero: ");
            array[i] = lector.nextInt();
            System.out.println("Array (" + (i+1) + ") = " + array[i]);
            lector.close();
        }
    }
}
