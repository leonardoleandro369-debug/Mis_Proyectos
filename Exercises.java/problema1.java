import java.util.Scanner;

public class problema1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.close();
        System.out.println("ingrese el precio del producto en soles: ");
        double precio = sc.nextDouble();
        System.out.println("el precio del producto es: " + precio + " soles");
        double descuento = precio - (precio*15)/100;
        System.out.println("el precio con descuento es de: " + descuento + " soles");
    }
}
