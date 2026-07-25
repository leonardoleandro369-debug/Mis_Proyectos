public class exercise14 {
    public static void main(String[] args) {
        int num = 2;
        for (int i = 0; i <= 100; i++) {
            num = num + 1;
            if (num %2 == 0) {
                System.out.println("");
            } else {
                if (num%num == 0 || num%1 == 0) {
                    System.out.println(num);
                }
            }
        }
    }
}
