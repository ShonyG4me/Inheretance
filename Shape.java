public class Shape {

    private String color;
    private boolean filled;

    //no arg constructor
    public Shape() {

    }

    //arg constructor
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    //getter & sitter color
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //  getter = boolean call isFilled & sitter
    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

//toString


    @Override
    public String toString() {
        return "Shape with color of "+ color + " and " + (filled ? " filled " : " Not filled ");
    }
}

