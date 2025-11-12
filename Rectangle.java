public class Rectangle {
    double length;
    double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    void calculeerea() {
        double erea = length * width;
        System.out.println("erea is:" + erea + "m^2");

    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(3, 6);
        rectangle.calculeerea();

    }
}
