public class Circle {
    double radius;
    public Circle(double radius){
        this.radius=radius;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
    public double getCircumference(){
        return Math.PI * radius * 2;
    }

    public static void main(String[] args) {
        Circle circle =new Circle(4);
        System.out.println("aire de circle est :" + circle.getArea());
        System.out.println(" Circumference de circle est :" + circle.getCircumference());
    }
}
