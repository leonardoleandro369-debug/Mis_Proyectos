import java.util.Scanner;

public class exercise13 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int num;
        for (int i = 1; i <= 100; i++) {
            System.out.println("ingrese un numero:");
            num = lector.nextInt();
            if (num%2 ==0) {
                System.out.println("NO es primo!");
            } else {
                if (num/num == 1 && num/1 ==num) {
                    System.out.println("el numero " + num + " es primo");
                }
            }
        }
    }
}
