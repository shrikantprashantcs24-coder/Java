import CIE.*;
import SEE.*;
import java.util.Scanner;

public class FinalMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("USN: ");
            String usn = sc.next();
            System.out.print("Name: ");
            String name = sc.next();
            System.out.print("Semester: ");
            int sem = sc.nextInt();

            int[] im = new int[5];
            int[] em = new int[5];

            System.out.println("Enter Internal Marks:");
            for (int j = 0; j < 5; j++)
                im[j] = sc.nextInt();

            System.out.println("Enter SEE Marks:");
            for (int j = 0; j < 5; j++)
                em[j] = sc.nextInt();

            Internals in = new Internals(im);
            External ex = new External(usn, name, sem, em);

            System.out.println("Final Marks:");
            for (int j = 0; j < 5; j++) {
                System.out.println(
                    "Course " + (j + 1) + ": " + (in.imarks[j] + ex.emarks[j])
                );
            }
        }
    }
}
