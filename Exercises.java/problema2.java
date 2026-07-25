public class problema2 {
    public static void main(String[] args){
        int Libro1;
        Libro1 = 30;
        int Libro2; 
        Libro2 = 35;
        int Libro3;
        Libro3 = 55;
        double descuento1 = Libro1 - (Libro1*25)/100;
        System.out.println("el nuevo precio del libro de matematica es de: " + descuento1 + " soles");
        System.out.println("el precio del libro de informatica es de: " + Libro2 + " soles");
        double descuento3 = Libro3 + (Libro3*10)/100;
        System.out.println("el nuevo precio del libro de fisica es de: " + descuento3 + " soles");
        double Total = descuento1 + Libro2 + descuento3;
        System.out.println("El monto total a pagar es de: " + Total + " soles");


    }
}
