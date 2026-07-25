import java.util.Scanner;

public class practica1 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            System.out.println("ingrese las calificaciones del heroe para determinar su promedio: ");
            double calificacion1 = lector.nextDouble();
            double calificacion2 = lector.nextDouble();
            double calificacion3 = lector.nextDouble();
            double calificacion4 = lector.nextDouble();
            int prom;
            prom = (int)((calificacion1 + calificacion2 + calificacion3 + calificacion4)/4);

            String categoria = switch(prom) {
                case 5,6,7,8 -> "asistente";
                case 9,10,11,12 -> "ayudante de heroe";
                case 13,14,15,16 -> "heroe";
                case 17,18,19,20 -> "superheroe, FELICIDADES!";
                default -> "civil";

            };
            System.out.println(categoria);
        }
    }
}
