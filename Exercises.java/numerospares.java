public class numerospares {
    public static void main(String[] args) {
        long prod = 1;
        for (int i= 1; i < 20; i+= 2) {
            prod = prod * i;
        }
        System.out.println("producto de los 10 primeros numeros pares: " + prod);
    }
}
