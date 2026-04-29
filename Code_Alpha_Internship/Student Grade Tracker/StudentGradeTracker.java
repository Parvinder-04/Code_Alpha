import java.util.ArrayList;
import java.util.Scanner;
class Student {
    String name;
    ArrayList<Integer> marks;
    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>();
    }
    public void addMark(int mark) {
        marks.add(mark);
    }
    public double getAverage() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return marks.size() > 0 ? (double) total / marks.size() : 0.0;
    }
    public int getHighest() {
        int high = Integer.MIN_VALUE;
        for (int mark : marks) {
            if (mark > high) high = mark;
        }
        return high;
    }
    public int getLowest() {
        int low = Integer.MAX_VALUE;
        for (int mark : marks) {
            if (mark < low) low = mark;
        }
        return low;
    }
    public String toString() {
        return name + " | Avg: " + getAverage() + " | High: " + getHighest() + " | Low: " + getLowest();
    }
}
public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n>>> Student Grade Tracker <<<");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks to Student");
            System.out.println("3. Show All Reports");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students.add(new Student(name));
                    System.out.println("Student added successfully!");
                }
                case 2 -> {
                    if (students.isEmpty()) {
                        System.out.println("No students added yet.");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    Student found = null;
                    for (Student s : students) {
                        if (s.name.equalsIgnoreCase(name)) {
                            found = s;
                            break;
                        }
                    }
                    if (found == null) {
                        System.out.println("Student not found.");
                    } else {
                        System.out.print("Enter number of marks to add: ");
                        int count = sc.nextInt();
                        for (int i = 0; i < count; i++) {
                            System.out.print("Enter mark " + (i + 1) + ": ");
                            found.addMark(sc.nextInt());
                        }
                        System.out.println("Marks added successfully.");
                    }
                }
                case 3 -> {
                    if (students.isEmpty()) {
                        System.out.println("No students to show.");
                    } else {
                        System.out.println("\n--- Grade Report ---");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                }
                case 4 -> System.out.println("Exiting program. Thank you!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        sc.close();
    }
}