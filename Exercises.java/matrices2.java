public class matrices2 {
    public static void main(String[] args) {
        int[][] matriz = new int[3][4];
        matriz[0][0] = 12;
        matriz[0][1] = 10;
        matriz[0][2] = 8;
        matriz[0][3] = 31;
        matriz[1][0] = 2;
        matriz[1][1] = 6;
        matriz[1][2] = 11;
        matriz[1][3] = 25;
        matriz[2][0] = 28;
        matriz[2][1] = 5;
        matriz[2][2] = 19;
        matriz[2][3] = 4;
        System.out.println("matriz 1:");
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.printf("%4d.", matriz1[j]);
            }
            System.out.println();
        }
        int[][] matriz2 = new int[3][4];
        matriz2[0][0] = 22;
        matriz2[0][1] = 1;
        matriz2[0][2] = 9;
        matriz2[0][3] = 13;
        matriz2[1][0] = 9;
        matriz2[1][1] = 2;
        matriz2[1][2] = 10;
        matriz2[1][3] = 24;
        matriz2[2][0] = 7;
        matriz2[2][1] = 12;
        matriz2[2][2] = 0;
        matriz2[2][3] = 0;
        System.out.println("matriz 2:");
        for (int[] matriz21 : matriz2) {
            for (int j = 0; j < matriz21.length; j++) {
                System.out.printf("%4d.", matriz21[j]);
            }
            System.out.println();
        }
        int filas = matriz.length;
        int columnas = matriz[0].length;

        int[][] matriz3 = new int[filas][columnas];

        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                matriz3[i][j] = matriz[i][j] + matriz2[i][j];
            }
        }
        System.out.println("matriz 3: ");
        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                System.out.printf("%4d.", matriz3[i][j]);

            }
            System.out.println();
        }
    }
}
