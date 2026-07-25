import java.util.Scanner;
public class condicional4 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el precio del producto: ");
        double PrecioProducto = lector.nextInt();
        System.out.println("ingrese el numero del dia: ");
        int NumeroDia = lector.nextInt();
        if (PrecioProducto >= 50 && PrecioProducto <= 80 && NumeroDia == 1) {
            System.out.println("CAMBIO ACEPTADO!, GRACIAS POR SU COMPRA");
        } else {
            if (PrecioProducto <= 120) {
                System.out.println("CAMBIO ACEPTADO, GRACIAS POR SU COMPRA");
            } else {
                if ((PrecioProducto > 120) && (NumeroDia == 3) || (NumeroDia == 4)){
                    System.out.println("NO SE ACEPTA EL CAMBIO, RETIRESE");
                    lector.close();

                }

            } 

        }

    }
}
