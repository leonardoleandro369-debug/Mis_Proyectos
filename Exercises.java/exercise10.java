import java.util.Scanner;

public class exercise10 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int num = 0;
        int cont = 0;
        int suma = 0;
        float media = 0;
        for (int i = 0; i <= num; i=num) {
            System.out.println("ingrese n numeros: ");
            num = lector.nextInt();
            suma = suma + num;
            cont = cont + 1;
            if (num > 0) {
                media = (float)suma/cont;
            } else {
                System.out.println("la media total es: " + media);
                break;
            }
        }
    }
}
