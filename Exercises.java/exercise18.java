public class exercise18 {
    String[] productos = {"Detergente", "Pizza", "Leche"};
    double[] precios = {3.25, 12.90, 30.50};
    int[] cantidad = {6, 2, 12};
    public void GenerarTotal() {
        double Total = 0;
        StringBuilder lector = new StringBuilder();

        lector.append("============= BOLETA DE VENTA ===============\n");
        lector.append(String.format("%-10s %-8s %-8s %-8s\n","Producto", "Precio", "cant.", "Monto"));
        for (int i = 0; i < productos.length; i++) {
            double monto = precios[i] * cantidad[i];
            Total += monto;
            lector.append(String.format("%-10s %-8.2f %-8d %-8.2f\n", productos[i], precios[i], cantidad[i], monto ));
        }
        double igv = Total *0.18;
        double Total2 = Total * igv;

        lector.append("--------------------\n");
        lector.append(String.format("IGV: %.2f\n", igv));
        lector.append(String.format("Total: %.2f\n", Total2));
        lector.append("====================\n");

        System.out.println(lector.toString());
    }
    public static void main(String[] args) {
        new exercise18().GenerarTotal();
    }
}
