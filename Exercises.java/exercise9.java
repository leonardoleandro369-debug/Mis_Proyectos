import java.util.Scanner;

public class exercise9 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        int num = lector.nextInt();
        int suma = 0;
        float media;
        int elementos = 0;
        while (num > 0) {
            suma = suma + num;
            elementos++;
            if (num >= 0) {
                System.out.println("ingresar otro numero: ");
                num = lector.nextInt();
            }
        }
        if (elementos == 0) {
            System.out.println("SYNTAXIS ERROR! ");
        } else {
            media = (float)suma/elementos;
            System.out.println("la media total es: " + media);
        }
    }
}
