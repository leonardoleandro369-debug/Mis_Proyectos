import java.util.Scanner;
public class menu1 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            int opcion;

            String menu = """
                    Acciones disponibles:
                    [1] Agregar datos
                    [2] Ver promedio
                    [3] Salir
                    Ingrese una opcion: """;
            do {
                System.out.println(menu);
                opcion = lector.nextInt();
                lector.nextLine();
            } while (opcion != 3);
        }
    }
}
