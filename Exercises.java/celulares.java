import java.util.Scanner;
public class celulares {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            System.out.println("ingrese la marca de celular: ");
            String marca = lector.next();
            Double celular = switch(marca) {
                case "motorola" -> 29.90;
                case "LG" -> 36.00;
                case "Samsung" -> 46.80;
                case "Huawei" -> 62.00;
                case "iphone" -> 71.00;
                default -> 0.0;
            };
            System.out.println(celular + " soles");
            System.out.println("escriba el plazo de pago (en meses) para su descuento: ");
            int plazo = lector.nextInt();
            Double descuento = switch(plazo) {
                case 6 -> 1320.0/100;
                case 12 -> 1200.0/100;
                case 18 -> 11200.0/100;
                default -> 0.0;
            };
            System.out.println(descuento + "%");
            System.out.println("su monto final a pagar es de: ");
            System.out.print(celular - celular*(descuento/100) + " soles");
        }
        
    }
}
