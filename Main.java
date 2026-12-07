//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //shape
        System.out.println("---Shape---");
        Shape s1 = new Shape();
        System.out.println(s1);

        Shape s2 = new Shape("pink", false);
        System.out.println(s2);

        s2.setColor("red");
        s2.setFilled(true);

        System.out.println("color: " + s2.getColor() + "filled? " + s2.isFilled() );
        System.out.println(s2);

        //Circle
        System.out.println(" ");
        System.out.println("---Circle---");
        Circle c1 = new Circle();
        System.out.println(c1);

        Circle c2 = new Circle(2.7);
        Circle c3 = new Circle(4.0, "yellow", false);

        System.out.println(c2);
        System.out.println(c3);

        c1.setRadius(4.0);

        System.out.println("Radius: " + c1.getRadius());
        System.out.println("Area: " + c1.getArea() + ", Perimeter: " + c1.getPerimeter());

        //Rectangle
        System.out.println(" ");
        System.out.println("---Rectangle---");

        Rectangle r1 = new Rectangle();
        System.out.println(r1);

        Rectangle r2 = new Rectangle(2.0, 7.0);
        Rectangle r3 = new Rectangle(3.0, 7.0, "blue", true);

        System.out.println(r2);
        System.out.println(r3);

        r1.setWidth(6.0);
        r1.setLength(2.0);

        System.out.println("Width: " + r1.getWidth() + ", Length: " + r1.getLength());
        System.out.println("Area: " + r1.getArea() + ", Perimeter: " + r1.getPerimeter());

        //Square
        System.out.println(" ");
        System.out.println("---Square---");

        Square sq1 = new Square();
        System.out.println(sq1);

        Square sq2 = new Square(4.0);
        Square sq3 = new Square(5.0, "black", false);
        System.out.println(sq2);
        System.out.println(sq3);

        System.out.println("Area: " + sq3.getArea() + " ,Perimeter: " + sq3.getPerimeter());

        sq3.setSide(2.0);
        System.out.println("After setSide(2.0) : " + sq3);

        sq3.setWidth(7.0);
        System.out.println("After setWidth(7.0) : " + sq3);

    }
}