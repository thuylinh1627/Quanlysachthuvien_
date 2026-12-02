package BTTuan10;
public class rectangle extends shape{
    private double width;
    private double height;

    public rectangle(int width, int height, String color) {
        super(color);
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea() {
        return width * height;
    }
    @Override
    public String toString() {
        return super.toString() + ", Width: " + width + ", Height: " + height + ", Area: " + getArea();
    }
}