import java.util.Scanner;
public class cronometro {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int horas, minutos, segundos;
        System.out.println("ingrese las horas (0-23): ");
        horas = lector.nextInt();
        if ((horas > 23) || (horas < 0)) {
            System.out.println("horas no validas");
            lector.close();
        }
        System.out.println("ingrese los minutos (0-59): ");
        minutos = lector.nextInt();
        if ((minutos < 0) || (minutos > 59) ) {
            System.out.println("minutos no validos");
            
        }
        System.out.println("ingrese los segundos (0-59): ");
        segundos = lector.nextInt();
        if ((segundos < 0) || (segundos > 59)) {
            System.out.println("segundos no validos");
            
        }
        System.out.printf("Hora actual: %02d:%02d:%02d\n", horas, minutos, segundos);
        segundos += 1;
        if (segundos == 60) {
            segundos = 0;
            minutos += 1;
            if (minutos == 60) {
                minutos = 0;
                horas += 1;
                if (horas == 24) {
                    horas = 0;
                }
            }
        }
        System.out.printf("Hora después de un segundo: %02d:%02d:%02d\n", horas, minutos, segundos);
    } 
    
}
