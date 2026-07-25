public class multiplo5 {
    public static void main(String[] args) {
        System.out.println("multiplos de 5: ");
        int multiplo = 0;
        int res = 0;
        while (multiplo <= 100){
            System.out.println("multiplos del 0 al 100: " + res);
            multiplo = multiplo + 1;
            res = multiplo * 5;
        }
    }
}
