import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese su sueldo: ");
        double sueldo = lector.nextDouble();
        double des, des1;
        if (sueldo >= 800) {
            des = sueldo - sueldo*(0.05);
            System.out.println("su sueldo actual es: " + sueldo);
            System.out.println("sueldo retenido: " + des );

                } else {
                    if (sueldo >= 700 && sueldo <= 800) {
                        des1 = sueldo - sueldo*(0.02);
                        System.out.println("su sueldo actual es: " + sueldo);
                        System.out.println("sueldo retenido: " + des1);
                    } else {
                        System.out.println("su sueldo es de: " + sueldo);
                            lector.close();
                        }
                    }
                }
             }        

