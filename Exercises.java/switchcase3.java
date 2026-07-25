import java.util.Scanner;

public class switchcase3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el tipo de moneda (1=soles) (2=dolares) (3=euros): ");
        int moneda = lector.nextInt();
        String tipo = "";
        switch (moneda) {
            case 1 -> tipo = "soles";
            case 2 -> tipo = "dolares";
            case 3 -> tipo = "euros";
        }
        System.out.println("el tipo de moneda de cambio es: " + tipo.toUpperCase());
        lector.close();
        System.out.println("ingrese la moneda que desee cambiar (1=dolares) (2=euros): ");
        int cambio = lector.nextInt();
        String moneda2 = "";
        switch (cambio) {
            case 1 -> moneda2 = "dolares";
            case 2 -> moneda2 = "euros";
        }
        System.out.println("moneda cambiada a: " + moneda2.toUpperCase());
        System.out.println("ingrese valor a cambiar: ");
        double res;
        double valor = lector.nextDouble();
        res = valor*3.82;
        System.out.println("res = " + res);
        
    }
}
