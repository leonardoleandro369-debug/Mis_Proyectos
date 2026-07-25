import java.util.Scanner;

public class exercise15 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int num = 0;
        int cont = 0;
        int suma = 0;
        int media = 0;
        for (int i = 0; i <= num; i=num) {
            System.out.println("ingrese un numero:");
            num = lector.nextInt();
            if (cont <= 1000) {
                cont = cont + 1;
                suma = suma + num;
                media = suma/cont;
                System.out.println("suma acumulada: " + suma);
            }
            if (suma == 10000) {
                System.out.println("suma total: " + suma);
                System.out.println("numeros introducidos: " + cont);
                System.out.println("media total: " + media);
                break;
            }
        }
    }
}
