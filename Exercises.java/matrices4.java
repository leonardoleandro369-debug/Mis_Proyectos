import java.util.Scanner;

public class matrices4 {
    public static void main(String[] args ){
        Scanner lector = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        int sumaf1 = 0;
        int sumaf2 = 0;
        int sumaf3 = 0;
        double prom = 0;
        double prom2 = 0;
        double prom3 = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.println("ingrese los valores de la posicion i " + i + " y de j " + j);
                matriz[i][j] = lector.nextInt();
            }
        }
        System.out.println("matriz de 3x3: ");
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j< matriz.length; j++){
                System.out.printf(matriz[i][j] + "\t");
                sumaf1 = matriz[0][0] + matriz[0][1] + matriz[0][2];
                sumaf2 = matriz[1][0] + matriz [1][1] + matriz[1][2];
                sumaf3 = matriz[2][0] + matriz[2][1] + matriz[2][2];
                prom = sumaf1/3;
                prom2 = sumaf2/3;
                prom3 = sumaf3/3;
            }
            System.out.println();
        }
        System.out.println("suma por filas:");
        System.out.printf(sumaf1 + "\n");
        System.out.printf(sumaf2 + "\n");
        System.out.printf(sumaf3 + "\n");
        System.out.println("promedio por fila:");
        System.out.printf(prom + "\n");
        System.out.printf(prom2 + "\n");
        System.out.printf(prom3 + "\n");
    }
}
