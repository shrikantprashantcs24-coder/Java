import java.util.Scanner;

class WrongAgeException extends Exception {
    WrongAgeException(String msg) {
        super(msg);
    }
}

class Father {
    int fAge;

    Father(int age) throws WrongAgeException {
        if (age < 0)
            throw new WrongAgeException("Father age cannot be negative");
        fAge = age;
    }
}

class Son extends Father {
    int sAge;

    Son(int fAge, int sAge) throws WrongAgeException {
        super(fAge);

        if (sAge >= fAge)
            throw new WrongAgeException("Son age must be less than Father age");
        this.sAge = sAge;
    }
}

public class InheritanceExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Father age: ");
            int fAge = sc.nextInt();

            System.out.print("Enter Son age: ");
            int sAge = sc.nextInt();

            Son s = new Son(fAge, sAge);

            System.out.println("Father Age: " + s.fAge);
            System.out.println("Son Age: " + s.sAge);

        } catch (WrongAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
