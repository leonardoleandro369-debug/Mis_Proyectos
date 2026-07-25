import java.util.Scanner;
public class exercise19 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        //leer 5 numeros y luego mostrarlos en el mismo orden introducido
        int lista[] = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.println("ingrese un numero: ");
            lista[i] = lector.nextInt();
        }
        System.out.println("lista de numeros ingresados: ");
        for (int i = 0; i <5; i++) {
            System.out.println(lista[i]);
        }
    } 
}
