package BTTuan10;
public class triangle extends shape {
    private double base;
    private double height;
    public triangle(int base, int height, String color) {
        super(color);
        this.base = base;
        this.height = height;
    }
    @Override
    public double getArea() {
        return  base * height / 2.0;
    }
    @Override
    public String toString() {
        return super.toString() + ", Base: " + base + ", Height: " + height + ", Area: " + getArea();
    }
}