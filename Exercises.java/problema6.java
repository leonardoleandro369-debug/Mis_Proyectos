import java.util.Scanner;

public class problema6 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("escribir nombre de figura: ");
        String figura = lector.next();
        System.out.println("ingresar los lados de la figura: ");
        double lado1 = lector.nextDouble();
        double lado2 = lector.nextDouble();

        if (figura.equals("cuadrado")) {
            System.out.println(lado1 + " * " + lado2 + " = " + lado1*lado2 + " cm^2");
        } else {
            if (figura.equals("triangulo")) {
                System.out.println((lado1 + " * " + lado2) + " / " + 2 + " = " + (lado1*lado2)/2 + " cm^2");
            } else {
                if (figura.equals("circulo")) {
                    System.out.println(lado1 + " * " + lado1 + " * " + 3.14 + " = " + lado1*lado1*3.14 + " cm^2");
                } else {
                    if (figura.equals("rectangulo")) {
                        System.out.println(lado1 + " * " + lado2 + " = " + lado1*lado2 + " cm^2");
                        lector.close();
                    }
                }
            }
        }
    }
}
