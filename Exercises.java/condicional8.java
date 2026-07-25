import java.util.Scanner;
public class condicional8 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int examen;
        double pre;
        System.out.println("ingrese el puntaje del examen (0-100): ");
        examen = lector.nextInt();
        System.out.println("ingrese el promedio de preparatoria (0.0- 10.0)");
        pre = lector.nextDouble();
        if (examen >= 90 && pre >= 9.5) {
            System.out.println("felicidades, has sido admitido!");

        } else {
            if (examen <= 55 && pre < 5.0) {
                System.out.println("puntaje suficiente, pero promedio insuficiente. NO admitido!");
            } else {
                System.out.println("puntaje y promedio insuficiente, No admitido!");
                lector.close();
            }
        }
    }
}
