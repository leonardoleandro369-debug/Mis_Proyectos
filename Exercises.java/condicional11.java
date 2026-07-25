import java.util.Scanner;

public class condicional11 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero aleatorio: ");
        int num = lector.nextInt();
        if (num > 0) {
            if (num %2 == 0){
                System.out.println("el numero es par y positivo");
            } else {
                System.out.println("el numero es impar y negativo");
                lector.close();
            }
        }
    }
}
