package BTTuan10;
public class main {
    public static void main(String[] args) {
        rectangle r = new rectangle(5, 10, "Red");
        triangle t = new triangle(4, 6, "Blue");
        System.out.println("RECTANGLE");
        System.out.println(r.toString());
        System.out.println("\nTRIANGLE");
        System.out.println(t.toString());
    }
}