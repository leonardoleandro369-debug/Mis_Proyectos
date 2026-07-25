import java.util.Scanner;
public class Calculadora1 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            int opcion;
            System.out.println("ingresar 1er numero: ");
            int num1 = lector.nextInt();
            System.out.println("ingresar 2do numero: ");
            int num2 = lector.nextInt();
            System.out.println("selecciona un operador:");
            String menu = """
                    MENU: 
                    1. Suma
                    2. Resta
                    3. Multiplicacion
                    4. Division
                    5. Potencia
                    6. Salir
                Ingresar una opcion:_ """;
            do {
                System.out.println(menu);
                opcion = lector.nextInt();
                lector.nextLine();
                if (opcion == 1) {
                    int res = num1 + num2;
                    System.out.println(num1 + " + " + num2 + " = " + res);
                } else {
                    if (opcion == 2) {
                            int res = num1 - num2;
                            System.out.println(num1 + " - " + num2 + " = " + res);
                        } else {
                            if (opcion == 3) {
                                int res = num1 * num2;
                                System.out.println(num1 + " * " + num2 + " = " + res);
                            } else {
                                if (opcion == 4 && num2 != 0) {
                                    int res = num1/num2;
                                    System.out.println(num1 + " / " + num2 + " = " + res);
                                } else {
                                    if (opcion == 5) {
                                        double res = Math.pow(num1, num2);
                                        System.out.println(num1 + " ^ " + num2 + " = " + res);
                                    }
                                }
                            }
                        }
                }
            } while((opcion != 1) && (opcion != 2) && (opcion != 3) && (opcion != 4) && (opcion != 5) && opcion != 6);
        }
    } 
}
                            
                            
                        
        
