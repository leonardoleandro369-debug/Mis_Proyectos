import java.util.Scanner;

public class operadorcon {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese su edad: ");
        int edad = lector.nextInt();
        String mensaje = edad >= 18 ? "es mayor de edad " : "es menor de edad";
        System.out.println(mensaje);
    }
}
