public class exercise5 {
    public static void main(String[] args) {
            for (int i = 1; i <= 300; i ++) {
                int servicio = 5;
                String estado = "casado";
                double sueldo = 1500;
                if (servicio >= 5 && "casado".equals(estado)) {
                    sueldo = sueldo + (sueldo * 0.1);
                }
                System.out.println("empleado " + i + " S/." + sueldo);
            } 
    }
}
