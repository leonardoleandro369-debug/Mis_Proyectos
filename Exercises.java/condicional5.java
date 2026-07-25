import java.util.Scanner;
public class condicional5 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el sexo de la persona (masculino = 1) (femenino = 2): ");
        int sexo = lector.nextInt();
        System.out.println("ingrese el sector al que pertenece (salud = 1) (educacion = 2) (transporte = 3): ");
        int sector = lector.nextInt();
        double descuento1, descuento2, descuento3, descuento4, descuento5, descuento6;
        if (sexo == 1 && sector == 1){
            descuento1 = 15000 + 15000*(0.2);
            System.out.println("la persona obtendra un descuento de " + descuento1);
        } else {
            if (sexo == 2 && sector == 2) {
                descuento2 = 12000 + 12000*(0.12);
                System.out.println("la persona obtendra un descuento de " + descuento2);
            } else {
                if (sexo ==1 && sector == 3) {
                    descuento3 = 18000 + 18000*(0.15);
                    System.out.println("la persona obtendra un descuento de " + descuento3);
                } else {
                    if (sexo == 2 && sector == 3) {
                        descuento4 = 18000 + 18000*(0.2);
                        System.out.println("la persona obtendra un descuento de " + descuento4);
                    } else {
                        if (sexo == 1 && sector == 2) {
                            descuento5 = 12000 + 12000*(0.11);
                            System.out.println("la persona obtendra un descuento de " + descuento5);
                        } else {
                            if (sexo == 2 && sector == 1) {
                                descuento6 = 15000 + 15000*(0.25);
                                System.out.println("la persona obtendra un descuento de " + descuento6);
                                lector.close();
                            }
                        }
                    }
                }
            }
        }
    }
}
