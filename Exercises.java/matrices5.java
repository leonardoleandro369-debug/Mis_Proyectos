import java.util.Scanner;
public class matrices5 {
    public static void main(String[] args){
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese el valor de M: ");
        int M = lector.nextInt();
        System.out.println("ingrese el valor N: ");
        int N = lector.nextInt();

        int[][] matriz1= new int[M][N];
        int elemento = 1;
        int pares = 0; 
        int mayores50 = 0; 
        int entre30y100 = 0;

        for (int i = 0; i < M; i++){
            for (int j = 0; j < N; j++){
                matriz1[i][j] = elemento++;
                if (matriz1[i][j] % 2 == 0) pares++;
                if (matriz1[i][j] > 50) mayores50++;
                if (matriz1[i][j] > 30 && matriz1[i][j] < 100) entre30y100++;
            }
        }
        System.out.println("\nMatriz " + M + "x" + N + ":");
        for (int[] fila : matriz1) {
            for (int num : fila) {
                System.out.print(num + "\t");
            }
            System.out.println();
        }
        System.out.println("\nCantidad de números pares: " + pares);
        System.out.println("Cantidad de números > 50: " + mayores50);
        System.out.println("Cantidad entre 31 y 99: " + entre30y100);
    }
}
