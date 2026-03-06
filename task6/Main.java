package task6;

public class Main {
    public static void main(String[] args) {
        Point p = new Point(0, 0);
        System.out.println("Point initial: " + p);
        p.moveUp();
        p.moveRight();
        System.out.println("Point after moving up and right: " + p);

        Circle c = new Circle(new Point(5, 5), 3);
        System.out.println("Circle initial: " + c);
        c.moveLeft();
        c.moveDown();
        System.out.println("Circle after moving left and down: " + c);
    }
}