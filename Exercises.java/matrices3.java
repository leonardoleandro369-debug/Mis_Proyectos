import java.util.Scanner;

public class matrices3 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        System.out.println("ingrese la cantidad de filas y columnas: ");
        int n = lector.nextInt();
        int[][] matrix  = new int[n][n];

        int elemento = 1;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                matrix[i][j] = elemento++;
            }
        }
        System.out.println("la matriz entrante es: ");
        for (int i = 0; i < n; i ++){
            for (int j = 0; j < n; j++){
                System.out.printf(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
