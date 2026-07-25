import java.util.Scanner;
public class NumeroNegativo {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int cont = 0;
        int cont2 = 0;
        for (int i = 0; i <= 10; i ++) {
            System.out.println("ingrese 10 numeros: ");
            int num = lector.nextInt();
            cont = cont + 1;
            if (num < 0) {
                cont2 = cont2 + 1;
                System.out.println("SE HA INTRODUCIDO UN NUMERO NEGATIVO!");
            }
        }
        System.out.println("cantidad de numeros negativos: " + cont2);
    }
}
