public class exercise25 {
    public static void main(String[] args) {
        int[] grupoA = {1, 2, 5, 10, 3};
        int[] grupoB = {9, 11, 1, 7, 2};
        boolean elemento = false;
        for (int i = 0; i < grupoA.length; i++){
            for (int j = 0; j < grupoB.length; j++) {
                if (grupoA[i] == grupoB[j]) {
                    elemento = true;
                    System.out.println("el elemento: " + grupoA[i] + " esta en ambos arreglos");
                }
            }
        }
        if (!elemento) {
            System.out.println("no hay elementos en comun!");
        }
    }
}
