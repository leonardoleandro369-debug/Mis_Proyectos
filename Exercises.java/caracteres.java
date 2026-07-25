import java.util.Scanner;

public class caracteres {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese una palabra u oracion: ");
        String cadena = lector.nextLine();
        lector.close();
        System.out.println("ingrese el caracter correspondiente: ");
        char caracter = lector.next().charAt(0);
        int veces = 0;
        for (int i = 0; i < cadena.length(); i++) {

            if (cadena.charAt(i) == caracter) {
                veces++;

            }
        }
        System.out.println("el caracter " + caracter + " se repite " + veces + " en la cadena " + cadena );
    }
}
