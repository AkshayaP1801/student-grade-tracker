
import java.util.Scanner;

public class StudentGradeTracker {

    static String[] names = new String[100];
    static int[][] marks = new int[100][5];

    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {

        if (count >= 100) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.println("\n--- ADD STUDENT ---");

        System.out.print("Enter Student Name: ");
        names[count] = sc.nextLine();

        String[] subjects = {
            "Tamil", "English", "Maths",
            "Science", "Social"
        };

        for (int i = 0; i < 5; i++) {

            System.out.print("Enter " + subjects[i] + " Mark: ");

            marks[count][i] = sc.nextInt();

        }

        sc.nextLine();

        count++;

        System.out.println("Student Added Successfully!");
    }

    public static void main(String[] args) {

        addStudent();

        System.out.println("\nStudent Name: " + names[0]);

        System.out.println("Student Added: " + count);

        sc.close();
    }
}
