public class matrices1 {
    public static void main(String[] args){
        int[][] datos = new int[3][3];
        datos[0][1] = 12;
        datos[1][0] = 20;
        datos[2][2] = 6;

        for (int[] dato : datos) {
            for (int j = 0; j < datos[0].length; j++) {
                System.out.printf("%2d.", dato[j]);
            }
            System.out.println();
        }
    }
}
