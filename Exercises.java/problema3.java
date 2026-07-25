public class problema3 {
    public static void main(String[] args) {
        int sueldo;
        sueldo = 1100;
        int escolaridad;
        escolaridad = 400;
        int servicio;
        servicio = (sueldo*5)/100;
        double descuento1 = sueldo + (sueldo*12)/100;
        double total = descuento1 + escolaridad + servicio;
        System.out.println("el sueldo que recibira al final del mes: " + total + " soles");



    }
}
