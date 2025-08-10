import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");

        // Input student data
        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();
        scanner.nextLine(); // consume newline

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String name = scanner.nextLine();

            System.out.print("Enter grade for " + name + ": ");
            double grade = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            students.add(new Student(name, grade));
        }

        // Process data
        double total = 0;
        double highest = -1;
        double lowest = 101;
        String topStudent = "", bottomStudent = "";

        for (Student student : students) {
            total += student.grade;

            if (student.grade > highest) {
                highest = student.grade;
                topStudent = student.name;
            }

            if (student.grade < lowest) {
                lowest = student.grade;
                bottomStudent = student.name;
            }
        }

        double average = total / students.size();

        // Display summary
        System.out.println("\n=== Summary Report ===");
        for (Student student : students) {
            System.out.println(student.name + " - Grade: " + student.grade);
        }

        System.out.printf("\nAverage Grade: %.2f%n", average);
        System.out.printf("Highest Grade: %.2f (by %s)%n", highest, topStudent);
        System.out.printf("Lowest Grade: %.2f (by %s)%n", lowest, bottomStudent);

        scanner.close();
    }
}
