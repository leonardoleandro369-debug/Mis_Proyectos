import java.util.Scanner;

public class exercise7 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese su sueldo actual: ");
        int sueldo = lector.nextInt();
        int mayor = 0;
        int suma = 0;
        for (int i = 1; i < 10; i ++) {
            if (sueldo > 1000) {
                mayor = mayor + 1;
                suma = suma + sueldo;
                System.out.println("suma total: " + "S/." + suma);
                System.out.println("mayores de 1000: " + mayor);
            } else {
                System.out.println("su sueldo sigue siendo: " + "S/." + sueldo);
            }
        }
    }
}
