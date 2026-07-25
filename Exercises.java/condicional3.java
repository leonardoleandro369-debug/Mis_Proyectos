import java.util.Scanner;
public class condicional3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el sexo de la persona: ");
        System.out.println("ingrese la edad de la persona: ");
        int edad = lector.nextInt();
        if (edad >= 65 ) {
            System.out.println("la persona ya puede jubilarse");
        } else {
            if (edad == 60 && edad > 59) {
             System.out.println("la persona ya puede jubilarse");
            }else {
                if (edad < 59)
                    System.out.println("la persona aun NO pueded jubilarse");
            }
            lector.close();
}
    }
}























