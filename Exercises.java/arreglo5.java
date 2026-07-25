
import java.util.Arrays;

public class arreglo5 {
    public static void main(String[] args) {
        char[] letras = {'c', 'd', 'e', 'f', 'g', 'a'};
        char[] caracteres = {'C', 'b', 'e', 'f', 'g', 'a'};
        boolean iguales = Arrays.equals(letras, caracteres);
        System.out.println(iguales ? "son iguales" : "son diferentes");
    }
}
