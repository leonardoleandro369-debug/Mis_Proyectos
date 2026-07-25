public class switchcase2 {
    public static void main(String[] args) {
        int puntaje = 1;
        String categoria = "";
        switch (puntaje) {
            case 0, 1, 2, 3, 4 -> categoria = "descartado";
            case 5 -> categoria = "en suspenso";
            case 6 -> categoria = "aceptable";
            case 7,8 -> categoria = "notable";
            case 9,10 -> categoria = "sobresaliente";

        }
        System.out.println("categoria obtenida: " + categoria.toUpperCase());
    }
    
}
