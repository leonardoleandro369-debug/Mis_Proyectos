public class matrices6 {
    public static void main(String[] args){
        int[][] datos = {{12, 6, 18}, {10, 25, 30}, {5, 14, 21}};
        int[][] copia = new int[3][3];
        System.arraycopy(datos, 0, copia, 0, datos.length);

        for (int[] copia1 : copia) {
            for (int j = 0; j < copia.length; j++) {
                System.out.printf("%4d ", copia1[j]);
            }
            System.out.println();
        }
    }
}
