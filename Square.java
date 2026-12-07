public class Square extends Rectangle {

    //no arg con
    public Square() {
        super();
    }

    // arg con
    public Square(double side) {
        super(side, side);
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    //getter & sitter side
    public double getSide() {
        return getWidth();
    }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    //override setWidth & setLength 'to make them equal as side'
    @Override
    public void setWidth(double side) {
        setSide(side);
    }

    @Override
    public void setLength(double side) {
        setSide(side);
    }
    //toString

    @Override
    public String toString() {
        return "A Sqare with side = " + getSide() + ",which a subclass of" + super.toString();
    }
}
