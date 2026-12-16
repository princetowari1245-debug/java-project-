import java.util.*;

public class StudentGradeTracker {
    static class Student {
        private final String name;
        private final String rollNo;
        private final List<Double> marks = new ArrayList<>();

        Student(String name, String rollNo) {
            this.name = name;
            this.rollNo = rollNo;
        }
        void addMark(double mark) { marks.add(mark); }
        double average() {
            return marks.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        }
        double highest() { return marks.stream().mapToDouble(Double::doubleValue).max().orElse(0); }
        double lowest() { return marks.stream().mapToDouble(Double::doubleValue).min().orElse(0); }
        String getName() { return name; }
        String getRollNo() { return rollNo; }
        List<Double> getMarks() { return marks; }
        String grade() {
            double a = average();
            if (a >= 90) return "A+";
            if (a >= 80) return "A";
            if (a >= 70) return "B";
            if (a >= 60) return "C";
            if (a >= 50) return "D";
            return "F";
        }
        void printReport() {
            System.out.printf("%-15s %-12s %-25s %8.2f %8.2f %8.2f %-4s%n",
                name, rollNo, marks, average(), highest(), lowest(), grade());
        }
    }

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }
    private static double readMark() {
        while (true) {
            System.out.print("Enter mark (0-100): ");
            try {
                double m = Double.parseDouble(sc.nextLine().trim());
                if (m >= 0 && m <= 100) return m;
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid mark. Try again.");
        }
    }
    private static void addStudent() {
        System.out.print("Student name: ");
        String name = sc.nextLine().trim();
        System.out.print("Roll number: ");
        String roll = sc.nextLine().trim();
        if (name.isEmpty() || roll.isEmpty()) {
            System.out.println("Name and roll number cannot be empty."); return;
        }
        for (Student s : students) {
            if (s.getRollNo().equalsIgnoreCase(roll)) {
                System.out.println("That roll number already exists."); return;
            }
        }
        Student s = new Student(name, roll);
        int count = readInt("Number of subject marks: ", 1, 20);
        for (int i = 1; i <= count; i++) {
            System.out.println("Subject " + i);
            s.addMark(readMark());
        }
        students.add(s);
        System.out.println("Student added successfully.");
    }
    private static void showReport() {
        if (students.isEmpty()) { System.out.println("No student records yet."); return; }
        System.out.printf("%-15s %-12s %-25s %8s %8s %8s %-4s%n",
            "Name", "Roll No", "Marks", "Average", "Highest", "Lowest", "Grade");
        for (Student s : students) s.printReport();
        Student top = Collections.max(students, Comparator.comparingDouble(Student::average));
        System.out.println("Top student: " + top.getName() + " (" + top.average() + "%)");
    }
    private static void searchStudent() {
        System.out.print("Enter roll number: ");
        String roll = sc.nextLine().trim();
        for (Student s : students) {
            if (s.getRollNo().equalsIgnoreCase(roll)) {
                s.printReport(); return;
            }
        }
        System.out.println("Student not found.");
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("\\n=== STUDENT GRADE TRACKER ===");
            System.out.println("1. Add student and marks");
            System.out.println("2. Display all student reports");
            System.out.println("3. Search student by roll number");
            System.out.println("4. Exit");
            int choice = readInt("Choose: ", 1, 4);
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> showReport();
                case 3 -> searchStudent();
                case 4 -> { System.out.println("Thank you!"); return; }
            }
        }
    }
}
