import java.util.Random;

public class calificaciones {
    public static void main(String[] args) {
        int [] array = new int[20];
        Random mRandom = new Random();

        for (int i = 0; i < array.length; i++) {

            array[i] = mRandom.nextInt(20);
            

        }
        System.out.println();

        System.out.println("lista de calificaciones: ");

        for (int i = 0; i < array.length; i++) {
            System.out.println("calificaciones del alumno : " + (i+1) + " es " + array[i] + " = " + (array[i] >= 14 ? "APROBADO" : "REPROBADO"));
        }
    }
}
