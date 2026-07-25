import java.util.Scanner;
public class condicional2 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el primer numero: ");
        int n1 = lector.nextInt();
        System.out.println("ingrese el segundo numero: ");
        int n2 = lector.nextInt();
        System.out.println("ingrese el tercer numero: ");
        int n3 = lector.nextInt();
        if (n3 >= n2 + 1 && n1 != n1+2){
            System.out.println("es una progresion aritmetica");
            } else {
                System.out.println("NO es una progresion aritmetica");
                lector.close();
            }
       }
}
