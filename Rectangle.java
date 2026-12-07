public class Rectangle extends Shape {

    private double width;
    private double length;

    //no arg con
    public Rectangle() {
        super();
        this.length = 1.0;
        this.width = 1.0;
    }

    // arg con
    public Rectangle(double width, double length) {
        super();
        this.width = width;
        this.length = length;
    }

    public Rectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    //getter & sitter width
    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    //getter & sitter length
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    //get Area and perimeter
    public double getArea() {
        return width * length;
    }

    public double getPerimeter() {
        return 2 * (width + length);
    }
    //toString

    @Override
    public String toString() {
        return "Rectangle woth width=" + width + " and length= " + length + "which is subclass of " + super.toString();
    }
}
