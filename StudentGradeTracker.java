
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> marks = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks (0-100): ");
            double score = sc.nextDouble();
            sc.nextLine();

            if (score < 0 || score > 100) {
                System.out.println("Invalid marks! Try again.");
                i--;
                continue;
            }

            names.add(name);
            marks.add(score);
        }

        double total = 0;
        double highest = marks.get(0);
        double lowest = marks.get(0);

        System.out.println("\n===== STUDENT REPORT =====");

        for (int i = 0; i < n; i++) {

            System.out.println("Name: " + names.get(i));
            System.out.println("Marks: " + marks.get(i));

            if (marks.get(i) >= 90) {
                System.out.println("Grade: A");
            } 
            else if (marks.get(i) >= 75) {
                System.out.println("Grade: B");
            } 
            else if (marks.get(i) >= 60) {
                System.out.println("Grade: C");
            } 
            else if (marks.get(i) >= 40) {
                System.out.println("Grade: D");
            } 
            else {
                System.out.println("Grade: F");
            }
            
            if (marks.get(i) >= 40) {
                System.out.println("Result: Pass");
            } else {
                System.out.println("Result: Fail");
            }

            total += marks.get(i);

            if (marks.get(i) > highest) {
                highest = marks.get(i);
            }

            if (marks.get(i) < lowest) {
                lowest = marks.get(i);
            }
        }

        double average = total / n;

        System.out.println("\n===== SUMMARY REPORT =====");
        System.out.println("Total Students: " + n);
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}
