import java.util.Scanner;

public class binarios {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        lector.close();
        int num = lector.nextInt();
        
        String bin = "";
        while(num > 0){

            if (num % 2 == 0) {

                bin = "0" + bin;
            }else{
                bin = "1" + bin;
            }
            num = num/2;
        }
        System.out.println(bin);
    }

}
