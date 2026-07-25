import java.util.Scanner;

public class condicional12 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        int num1 = lector.nextInt();
        System.out.println("ingrese otro numero: ");
        int num2 = lector.nextInt();
        System.out.println("desea multiplicar (+ - * /): ");
        char operacion = lector.next().charAt(0);
        if (operacion == '+' || operacion == '-') {
            if (operacion == '+') {
                System.out.println("Resultado: " + (num1 + num2));
            } else {
                System.out.println("Resultado: " + (num1 - num2));
            }
        } else {
            switch (operacion) {
                case '*' -> System.out.println("Resultado: " + (num1 * num2));
                case '/' -> {
                    if (num2 != 0) {
                        System.out.println("Resultado: " + (num1 / num2));
                    } else {
                        System.out.println("Error: No se puede dividir entre cero.");
                    }
                }
                default -> {
                    System.out.println("Operación no válida.");
                    lector.close();
                }
            }
        }
    }
}
