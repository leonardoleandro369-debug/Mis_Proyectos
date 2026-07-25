import java.util.Scanner;

public class numeropareimpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese un numero: ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("Es par");
            } else {
                System.out.println("Es impar");
                sc.close();
            }


        }
    }

