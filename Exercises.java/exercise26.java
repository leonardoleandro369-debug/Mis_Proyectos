import java.util.Scanner;
public class exercise26 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int[] num = new int[5];
        for (int i = 0; i < 5; i++){
            System.out.println("ingrese 5 numeros:");
            num[i] = lector.nextInt();
        }
        if (num[0] > num[1] && num[0] > num[2] && num[0] > num[3] && num[0] > num[4]) {
            System.out.println(num[0] + " numero maximo");
        } else {
            if (num[1] > num[0] && num[1] > num[2] && num[1] > num[3] && num[1] > num[4]) {
                System.out.println(num[1] + " numero maximo");
            } else {
                if (num[2] > num[0] && num[2] > num[1] && num[2] > num[3] && num[2] > num[4]) {
                    System.out.println(num[2] + " numero maximo");
                } else {
                    if (num[3] > num[0] && num[3] > num[1] && num[3] > num[2] && num[3] > num[4]) {
                        System.out.println(num[3] + " numero maximo");
                    } else {
                        if (num[4] > num[0] && num[4] > num[1] && num[4] > num[2] && num[4] > num[3]) {
                            System.out.println(num[4] + " numero maximo");
                        }
                    }
                }
            }
        }
    }
}
