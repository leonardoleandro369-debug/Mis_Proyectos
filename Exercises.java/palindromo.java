import java.util.Scanner;

public class palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese la cadena: ");
        sc.close();
        String cadena = sc.next();

        String reversa = "";
        for (int i = cadena.length()-1; i >=0; i--) {

            reversa += cadena.charAt(i);

        }
        System.out.println(reversa);

    }
}
