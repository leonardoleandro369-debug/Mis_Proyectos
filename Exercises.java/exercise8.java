import java.util.Scanner;

public class exercise8 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int aprobados = 0;
        int desaprobados = 0;
        int condicionados = 0;
        for (int i = 1; i <= 6; i++) {
            System.out.println("ingrese las notas correspondientes (0 a 10): ");
            int nota = lector.nextInt();
            if (nota == 4){
                System.out.println("Alumno condicionado ");
                condicionados = condicionados + 1;
            } else {
                if (nota >= 5) {
                    System.out.println("Alumno aprobado! ");
                    aprobados = aprobados + 1;
                } else {
                    if (nota < 4) {
                        System.out.println("Alumno desaprobado");
                        desaprobados = desaprobados + 1;
                    }
                }
            }
        }
        System.out.println("cantidad de aprobados: " + aprobados);
        System.out.println("cantidad de desaprobados: " + desaprobados);
        System.out.println("cantidad de condicionados: " + condicionados);
    }
}
