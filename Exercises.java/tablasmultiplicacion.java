import java.util.Scanner;
public class tablasmultiplicacion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese un numero del 1 al 10: ");
        int num = sc.nextInt();
        System.out.println("tabla del: " + num);

        for (int i = 1; i <= 20; i ++){
            for (int j = 0; j< 20; j++) {
                System.out.println(num + " x " + i + " = " + (i*j));
            } 
            System.out.println();
            sc.close();
        }
    }
}
