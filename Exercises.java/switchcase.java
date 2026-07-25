public class switchcase {
    public static void main(String[] args) {
        int estadoProyecto = 1;
        String descripcion = "";

    switch (estadoProyecto) {
        case 0 -> descripcion = "Creado";
        case 1 -> descripcion = "Asignado";
        case 2 -> descripcion = "En progreso";
        case 3 -> descripcion = "Finalizado";
        case 4 -> descripcion = "Cancelado";
        case 5 -> descripcion = "Suspendido";
        default -> {
            }

    }
    System.out.println("el estado del proyecto esta: " + descripcion.toUpperCase());
    }
}
