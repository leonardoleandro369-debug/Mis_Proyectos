import java.util.Scanner;

public class exercise22 {
    public static void main(String[] args) {
        try (Scanner lector = new Scanner(System.in)) {
            int opcion;
            String[] nombre = new String[1];
            String[] apellido = new String[2];
            int[] edades = new int[1];
            for (int i = 0; i < 1; i++) {
            System.out.println("ingrese su nombre: ");
            nombre[i] = lector.nextLine();
            System.out.println("ingrese su apellido:");
            apellido[i] = lector.nextLine();
            System.out.println("introduzca su edad:");
            edades[i] = lector.nextInt();
            }
            String menu = """
                    Opciones disponibles para mostrar los datos en orden: 
                    1.- Ascendente (nombre, apellido, edad)
                    2.- Descendente (edad, apellido, nombre)
                    3.- Salir
                    Ingrese una opcion: """;
            do {
                System.out.println(menu);
                opcion = lector.nextInt();
                if (opcion == 1) {
                    int i = 0;
                    System.out.println(nombre[i]);
                    System.out.println(apellido[i]);
                    System.out.println(edades[i]);
                } else {
                    if (opcion == 2) {
                        int i = 0;
                        System.out.println(edades[i]);
                        System.out.println(apellido[i]);
                        System.out.println(nombre[i]);
                    }
                }
            } while (opcion != 3);
        }
    }
}
