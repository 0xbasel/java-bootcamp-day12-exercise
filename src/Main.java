public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape("Red", true);
        System.out.println(shape);

        System.out.println("==============================");

        Circle c1 = new Circle(4, "Yellow", true);
        System.out.println("==============================");
        System.out.println(c1);
        System.out.println("Circle area: " + c1.getArea());
        System.out.println("Circle perimeter: " + c1.getPerimeter());

        System.out.println("==============================");

        Circle c2 = new Circle(2);
        System.out.println(c2);
        System.out.println("Circle area: " + c2.getArea());
        System.out.println("Circle perimeter: " + c2.getPerimeter());

        System.out.println("==============================");

        Rectangle r1 = new Rectangle(5, 10, "Purple", true);
        System.out.println(r1);
        System.out.println("Rectangle area: " + r1.getArea());
        System.out.println("Rectangle perimeter: " + r1.getPerimeter());

        System.out.println("==============================");

        Rectangle r2 = new Rectangle(15, 15);
        System.out.println(r2);
        System.out.println("Rectangle area: " + r2.getArea());
        System.out.println("Rectangle perimeter: " + r2.getPerimeter());

        System.out.println("==============================");

        Square s1 = new Square(5);
        System.out.println(s1);
        System.out.println("Square area: " + s1.getArea());
        System.out.println("Square perimeter: " + s1.getPerimeter());

        System.out.println("==============================");

        Square s2 = new Square(10, "Black", true);
        System.out.println(s2);
        System.out.println("Square area: " + s2.getArea());
        System.out.println("Square perimeter: " + s2.getPerimeter());
    }
}