public class matrices8 {
    public static void main(String[] args){
        int[][] t = {{12, 10, 6, 2, 56}, {1, 8, 20, 25, 4}, {45, 30, 80, 11, 0}, {76, 44, 23, 10, 4}, {34, 25, 13, 19, 21}};
        int[][] tcopy = new int[5][5];
        System.arraycopy(t, 0, tcopy, 0, t.length);
        for (int[] t1 : t) {
            for (int j = 0; j < t.length; j++) {
                System.out.printf("%8d", t1[j]);
            }
            System.out.println();
        }
    }
}
