public class matrices7 {
    public static void main(String[] args){
        int[][] notas = {{12, 10, 14, 12}, {11, 9, 9, 9}, {18, 20, 15, 17}, {16, 12, 20, 16}};
        int[][] matriz = new int[4][4];
        System.arraycopy(notas, 0, matriz,0, notas.length);
        
        System.out.println("========== REPORTE DE NOTAS =============");
        System.out.println("NOTAS:PC1    PC2     PC3     PROM");
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++) {
                System.out.printf("%8d", matriz[i][j]);
            }
            System.out.println();
        }
        System.out.println("========== 25 - 06 - 2025 ===============");
    }
}
