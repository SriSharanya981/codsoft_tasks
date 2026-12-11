
import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Subjects: ");
        int subjects = sc.nextInt();

        if (subjects <= 0) {
            System.out.println("Invalid number of subjects!");
            sc.close();
            return;
        }

        int total = 0;

        for (int i = 1; i <= subjects; i++) {

            System.out.print("Enter marks for Subject " + i + ": ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                sc.close();
                return;
            }

            total += marks;
        }

        double average = (double) total / subjects;

        String grade;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n================================");
        System.out.println("         STUDENT RESULT");
        System.out.println("================================");

        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total + "/" + (subjects * 100));
        System.out.printf("Percentage   : %.2f%%\n", average);
        System.out.println("Grade        : " + grade);

        System.out.println("================================");

        sc.close();
    }
}
