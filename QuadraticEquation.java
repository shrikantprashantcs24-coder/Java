import java.util.Scanner;

class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Discriminant > 0");
            System.out.println("Two real and distinct roots:");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        }
        else if (d == 0) {
            double x = -b / (2 * a);
            System.out.println("Discriminant = 0");
            System.out.println("One real and equal root:");
            System.out.println("x = " + x);
        }
        else {
            System.out.println("Discriminant < 0");
            System.out.println("No real solutions");
        }
    }
}
