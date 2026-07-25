public class matrices9 {
    public static void main(String[] args){
        int sumaf1 = 2 + 18;
        int sumaf2 = 7 + 40;
        int sumaf3 = 10 + 1;
        int sumaf4 = 6 + 17;
        int sumaf5 = 12 + 28;
        int sumaf6 = 20 + 23;
        int sumaf7 = 25 + 30;
        int sumaf8 = 13 + 11;
        int sumaf9 = 14 + 4;
        int[][] matriz1 = {{2, 7, 10}, {6, 12, 20}, {25, 13, 14}};
        int[][] matriz2 = {{18, 40, 1}, {17, 28, 23}, {30, 11, 4}};
        int[][] matriz3 = {{sumaf1, sumaf2, sumaf3}, {sumaf4, sumaf5, sumaf6}, {sumaf7, sumaf8, sumaf9}};
        int[][] copia1 = new int[3][3];
        int[][] copia2 = new int[3][3];
        int[][] copia3 = new int[3][3];
        System.arraycopy(matriz1, 0, copia1, 0, matriz1.length);
        System.arraycopy(matriz2, 0, copia2, 0, matriz2.length);
        System.arraycopy(matriz3, 0, copia3, 0, matriz3.length);



        System.out.println("matriz 1:");
        for (int i = 0; i < matriz1.length; i++){
            for (int j = 0; j < matriz1.length; j++){
                System.out.printf("%4d", matriz1[i][j]);
            }
            System.out.println();
        }
        
        System.out.println("matriz 2:");
        for (int f = 0; f < matriz2.length; f++){
            for (int c = 0; c < matriz2.length; c++){
                System.out.printf("%4d", matriz2[f][c]);
            }
            System.out.println();
        }

        System.out.println("matriz1 + matriz2:");
        for (int m = 0; m < matriz3.length; m ++) {
            for (int n = 0; n < matriz3.length; n++){
                System.out.printf("%4d", matriz3[m][n]);
            }
            System.out.println();
        }

    }
}
