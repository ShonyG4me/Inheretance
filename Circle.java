public class Circle extends Shape {

    private double radius;

    //no arg cons
    public Circle() {
        super();
        this.radius = 1.0;
    }

    // arg cons
    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    // arg cons
    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    //getter & sitter Radius
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    //get Area
    public double getArea() {
        return Math.PI * radius * radius;
    }

    //get perimeter
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    //toString

    @Override
    public String toString() {
        return "Acircle with radius = " + radius + ", which is a cubclass of " + super.toString();
    }

}
