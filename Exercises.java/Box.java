public class Box {
    public double width;
    public double height;
    public double depth;

    public Box() {
        width = height = depth = 10;
        System.out.println("Constructing box");
    }

    public Box(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
    public class test {
        public static void main(String[] args) {
            Box myBox = new Box();
            System.out.printf("Volume = %9.2f cm3\n", myBox.width * myBox.height * myBox.depth);

            Box yourBox = new Box(12.5, 10.14, 18.2);
            System.out.printf("Volume = %9.2f cm3\n", yourBox.width * yourBox.height * yourBox.depth);
        }
    }
}
