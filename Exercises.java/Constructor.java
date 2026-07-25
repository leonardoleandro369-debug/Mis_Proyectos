public class Constructor {
    public double width;
    public double height;
    public double depth;


    public Constructor() {
        width = 10;
        height = 10;
        depth = 10;

        System.out.println("Constructing box!");
    }
    public class Prueba {
        public static void main(String[] args) {
            Constructor myConstructor = new Constructor();
            System.out.printf("Volume = %9.2f cm3", myConstructor.width * myConstructor.height * myConstructor.depth);
        }
    }
}