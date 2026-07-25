import java.util.Scanner;
public class calculadora {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el 1er numero: ");
        int num1 = lector.nextInt();
        System.out.println("ingrese el 2do numero: ");
        int num2 = lector.nextInt();
        System.out.println("seleccione la operacion:  (+ - * /)");
        String res = lector.next();
        if (res.equals("+")) {
            System.out.println(num1 + " + " + num2 + " = " + (num1 + num2) );
        } else {
            if (res.equals("*")) {
                System.out.println(num1 + " * " + num2 + " = " + (num1*num2));
            } else {
                if (res.equals("-")) {
                    System.out.println(num1 + " - " + num2 + " = " + (num1-num2));
                } else {
                    if (res.equals("/")) {
                        System.out.println(num1 + " / " + num2 + " = " + (num1/num2));
                        lector.close();
                    }
                }
            }
        }
    }
}
