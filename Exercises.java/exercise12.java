import java.util.Scanner;

public class exercise12 {
    public static void main(String[] args) {
        Scanner lector= new Scanner(System.in);
        int num;
        int pos = 0;
        int neg = 0;
        for (int i = 0; i <= 10; i++){
            System.out.println("ingrese 10 numeros: ");
            num = lector.nextInt();
            if (num > 0) {
                pos = pos + 1;
            }
            if (num < 0) {
                neg = neg + 1;
            }
        }
        System.out.println("cantidad de positivos: " + pos);
        System.out.println("cantidad de negativos: " + neg);
    }
}
