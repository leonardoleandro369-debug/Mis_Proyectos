public class DoWhile {
    public static void main(String[] args) {
        int num = 0;
        int res = 0;
        System.out.println("multiplos de 5 (0 a 100):");
        do {
            num = num + 1;
            res = num * 5;
        } while (num <= 100);
            System.out.println(res);
    }
}
