import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            System.out.println("ingrese la nota del estudiante: ");
            double nota = lector.nextDouble();
            if (nota < 0 || nota > 20) {
                System.out.println("nota invalida, porfavor ingresar de 0 a 20");
                return;
            }
            String mencion = (nota >= 18 && nota <= 20) ? "Excelente" :
            (nota > 15 && nota <= 18) ? "Bueno" :
            (nota >= 13 && nota <= 15) ? "Regular" :
            "Deficiente";
            String mensaje = "Usted obtuvo la mencion de #mencion#";
            mensaje = mensaje.replace("#mencion", mencion);

            System.out.println(mensaje);
        }
    }
}
