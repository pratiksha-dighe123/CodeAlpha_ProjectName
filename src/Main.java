import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Details of Student " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, marks));
        }

        int total = 0;
        int highest = students.get(0).getMarks();
        int lowest = students.get(0).getMarks();

        System.out.println("\n----- Student Report -----");

        for (Student s : students) {

            System.out.println("Name: " + s.getName());
            System.out.println("Marks: " + s.getMarks());

            total += s.getMarks();

            if (s.getMarks() > highest) {
                highest = s.getMarks();
            }

            if (s.getMarks() < lowest) {
                lowest = s.getMarks();
            }
        }

        double average = (double) total / students.size();

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
    }
}