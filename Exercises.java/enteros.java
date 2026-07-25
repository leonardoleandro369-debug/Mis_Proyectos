import java.util.Scanner;

public class enteros {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingresar un numero cualquiera: ");
        int numero = lector.nextInt();
        int pares = 0;
        int impares = 0;
        while (numero > 0 || numero < 0) {
            if (numero%2 == 0){
                System.out.println("el numero " + numero + " es par");
                pares = pares + 1;
            } else {
                System.out.println("el numero " + numero + " es impar");
                impares = impares + 1;
            }
            numero = lector.nextInt();
        }
        while (numero == 0) {
            System.out.println("bucle terminado! ");
            System.out.println("cantidad total de pares: " + pares);
            System.out.println("cantidad total de impares: " + impares);
            break;
        }
    }
}
