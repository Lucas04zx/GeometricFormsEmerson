package FormsGeometrics;

public class Main {

    public static void main(String[] args) {
        Square square = new Square(4);
        System.out.println("Square area: " + square.calculateArea());
        square.draw();

        System.out.println();

        Rectangle rectangle = new Rectangle(5, 3);
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        rectangle.draw();

        System.out.println();

        Circle circle = new Circle(5);
        System.out.println("Circle area: " + circle.calculateArea());
        circle.draw();

        System.out.println();

        Triangle triangle = new Triangle(5, 4);
        System.out.println("Triangle area: " + triangle.calculateArea());
        triangle.draw();
    }
}
