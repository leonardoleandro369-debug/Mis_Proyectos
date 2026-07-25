import java.util.Scanner;
public class Suspendidos {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int cant = 0;
        int sus = 0;
        for (int i = 1; i <= 5; i ++) {
            System.out.println("ingrese las notas de 5 alumnos: ");
            int alumno = lector.nextInt();
            cant = cant + 1;
            if (alumno < 10) {
                sus = sus + 1;
                System.out.println("ALUMNO SUSPENDIDO!");
            }
        }
        System.out.println("cantidad de alumnos suspendidos: " + sus);
    }
}
