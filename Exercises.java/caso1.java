import java.util.Scanner;
public class caso1 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            int pares = 0;
            int multiplo9 = 0; 
            int entre10y30 = 0;
            String entrada;
            do {
                System.out.println("numero o S: ");
                entrada = lector.nextLine();
                if (!entrada.equalsIgnoreCase("S")) {
                    int n = Integer.parseInt(entrada);
                    if (n % 2 == 0) pares++;
                    if (n % 9 == 0) multiplo9++;
                    if (n >= 10 && n <= 30) entre10y30++;
                }
            } while (!entrada.equalsIgnoreCase("S"));
            System.out.println("Pares: " + pares + ", multiplo de 9: " + multiplo9 + " , entre 10 y 30: " + entre10y30);
        
        }
    }
}
