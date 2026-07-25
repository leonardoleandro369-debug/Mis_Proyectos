import java.util.Scanner;

public class problema4 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            System.out.println("ingrese la calificacion del estudiante para asignar su categoria: ");
            int num = lector.nextInt();
            String descripcion = switch (num) {
                case 1, 2, 3, 4, 5 -> "asistente" + " Suerte para la proxima!";
                case 6, 7, 8, 9, 10, 11 -> "ayudante" + " Esfuerzate mas!";
                case 12, 13, 14, 15, 16 -> "heroe" + " Sigue asi!";
                case 17, 18, 19, 20 -> "superheroe" + " Felicidades!";
                default -> "humano";
            };
            System.out.println(descripcion);
        }

    }
}
