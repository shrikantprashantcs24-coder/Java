import java.util.Scanner;

abstract class Shape {
    int a, b;
    abstract void printArea();
}

class Rectangle extends Shape {
    void printArea() {
        System.out.println("Area of Rectangle = " + (a * b));
    }
}

class Triangle extends Shape {
    void printArea() {
        System.out.println("Area of Triangle = " + (0.5 * a * b));
    }
}

class Circle extends Shape {
    void printArea() {
        System.out.println("Area of Circle = " + (3.14 * a * a));
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle r = new Rectangle();
        System.out.print("Enter length and breadth of Rectangle: ");
        r.a = sc.nextInt();
        r.b = sc.nextInt();
        r.printArea();

        Triangle t = new Triangle();
        System.out.print("Enter base and height of Triangle: ");
        t.a = sc.nextInt();
        t.b = sc.nextInt();
        t.printArea();

        Circle c = new Circle();
        System.out.print("Enter radius of Circle: ");
        c.a = sc.nextInt();
        c.printArea();
    }
}
