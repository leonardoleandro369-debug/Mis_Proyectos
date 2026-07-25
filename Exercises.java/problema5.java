import java.util.Scanner;
public class problema5 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            System.out.println("ingrese la cantidad de personas salvadas: ");
            int personas = lector.nextInt();

            String mensaje = personas >= 50 ? "heroe" : "ayudante";
            System.out.println(mensaje);
        }
    } 
}
