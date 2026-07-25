import java.util.Scanner;
public class condicional7 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese la edad de la persona: ");
        int edad = lector.nextInt();
        if (edad >= 18 && edad < 65) {
            System.out.println("la persona ya debe votar");
        } else {
            if (edad >= 65) {
                System.out.println("la persona ya no necesita votar");
            } else {
                    System.out.println("la persona aun no debe votar");
                    lector.close();
            }
        }
    }
}
