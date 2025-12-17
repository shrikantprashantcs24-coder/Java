import java.util.Scanner;

class Student {
    String usn, name;
    int[] credits = new int[5];
    int[] marks = new int[5];

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        usn = sc.next();
        System.out.print("Enter Name: ");
        name = sc.next();

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter credits of subject " + (i + 1) + ": ");
            credits[i] = sc.nextInt();
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    int gradePoint(int m) {
        if (m >= 90) return 10;
        else if (m >= 80) return 9;
        else if (m >= 70) return 8;
        else if (m >= 60) return 7;
        else if (m >= 50) return 6;
        else if (m >= 40) return 5;
        else return 0;
    }

    double calculateSGPA() {
        int totalCredits = 0;
        int totalPoints = 0;

        for (int i = 0; i < 5; i++) {
            totalCredits += credits[i];
            totalPoints += credits[i] * gradePoint(marks[i]);
        }
        return (double) totalPoints / totalCredits;
    }

    void display() {
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("SGPA: " + calculateSGPA());
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.accept();
        s.display();
    }
}
