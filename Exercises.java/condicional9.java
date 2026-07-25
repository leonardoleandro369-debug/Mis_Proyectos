import java.util.Scanner;

public class condicional9 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el 1er numero: ");
        int num1 = lector.nextInt();
        System.out.println("ingrese el 2do numero: ");
        int num2 = lector.nextInt();
        double res = num1 + num2;
        if (res >= 100 && res <= 999) {
            System.out.println("num1 + num2 = " + res);
            System.out.println("el resultado es de 3 digitos");
            lector.close();
        } 
    }
}
