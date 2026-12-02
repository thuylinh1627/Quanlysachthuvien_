package BTTuan10;
public class shape {
    private String color;
    public shape(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public double getArea() {
        return 0;
    }
    @Override
    public String toString() {
        return "Color: " + color;   
}
    }   