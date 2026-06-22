import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentGradeTracker {

    // ── Inner class to hold one student's data ──────────────────────────────
    static class Student {
        private String name;
        private ArrayList<Double> grades;

        public Student(String name) {
            this.name = name;
            this.grades = new ArrayList<>();
        }

        public void addGrade(double grade) {
            grades.add(grade);
        }

        public double getAverage() {
            if (grades.isEmpty()) return 0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        public double getHighest() {
            if (grades.isEmpty()) return 0;
            return Collections.max(grades);
        }

        public double getLowest() {
            if (grades.isEmpty()) return 0;
            return Collections.min(grades);
        }

        public String getLetterGrade() {
            double avg = getAverage();
            if (avg >= 90) return "A";
            else if (avg >= 80) return "B";
            else if (avg >= 70) return "C";
            else if (avg >= 60) return "D";
            else return "F";
        }

        public String getName()              { return name; }
        public ArrayList<Double> getGrades() { return grades; }
    }

    // ── Fields ───────────────────────────────────────────────────────────────
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // ── Entry point ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      Student Grade Tracker v1.0      ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGrade();
                case 3 -> viewStudent();
                case 4 -> printSummaryReport();
                case 5 -> removeStudent();
                case 6 -> { running = false; System.out.println("Goodbye!"); }
                default -> System.out.println("⚠  Invalid option. Please try again.\n");
            }
        }
        scanner.close();
    }

    // ── Menu ─────────────────────────────────────────────────────────────────
    private static void printMenu() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│               MAIN MENU             │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│  1. Add New Student                 │");
        System.out.println("│  2. Add Grade to Student            │");
        System.out.println("│  3. View Student Details            │");
        System.out.println("│  4. Print Summary Report            │");
        System.out.println("│  5. Remove Student                  │");
        System.out.println("│  6. Exit                            │");
        System.out.println("└─────────────────────────────────────┘");
    }

    // ── Feature 1: Add student ───────────────────────────────────────────────
    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name cannot be empty.\n"); return; }

        if (findStudent(name) != null) {
            System.out.println("⚠  Student '" + name + "' already exists.\n");
            return;
        }
        students.add(new Student(name));
        System.out.println("✔  Student '" + name + "' added successfully.\n");
    }

    // ── Feature 2: Add grade ─────────────────────────────────────────────────
    private static void addGrade() {
        if (students.isEmpty()) { System.out.println("No students registered yet.\n"); return; }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student s = findStudent(name);
        if (s == null) { System.out.println("⚠  Student not found.\n"); return; }

        double grade = readDouble("Enter grade (0 – 100): ");
        if (grade < 0 || grade > 100) {
            System.out.println("⚠  Grade must be between 0 and 100.\n"); return;
        }
        s.addGrade(grade);
        System.out.printf("✔  Grade %.1f added for %s.%n%n", grade, s.getName());
    }

    // ── Feature 3: View one student ──────────────────────────────────────────
    private static void viewStudent() {
        if (students.isEmpty()) { System.out.println("No students registered yet.\n"); return; }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student s = findStudent(name);
        if (s == null) { System.out.println("⚠  Student not found.\n"); return; }

        System.out.println("\n── Details for " + s.getName() + " ──");
        if (s.getGrades().isEmpty()) {
            System.out.println("  No grades recorded yet.\n");
            return;
        }
        System.out.println("  Grades   : " + s.getGrades());
        System.out.printf ("  Average  : %.2f (%s)%n", s.getAverage(), s.getLetterGrade());
        System.out.printf ("  Highest  : %.2f%n", s.getHighest());
        System.out.printf ("  Lowest   : %.2f%n%n", s.getLowest());
    }

    // ── Feature 4: Summary report ────────────────────────────────────────────
    private static void printSummaryReport() {
        if (students.isEmpty()) { System.out.println("No students registered yet.\n"); return; }

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                    SUMMARY REPORT                       ║");
        System.out.println("╠═══════════════════╦════════╦═════════╦════════╦═════════╣");
        System.out.println("║ Name              ║ Avg    ║ Highest ║ Lowest ║ Grade   ║");
        System.out.println("╠═══════════════════╬════════╬═════════╬════════╬═════════╣");

        double classTotal = 0; int count = 0;
        Student topStudent = null;

        for (Student s : students) {
            if (s.getGrades().isEmpty()) {
                System.out.printf("║ %-17s ║ %-6s ║ %-7s ║ %-6s ║ %-7s ║%n",
                        s.getName(), "N/A", "N/A", "N/A", "N/A");
            } else {
                System.out.printf("║ %-17s ║ %6.2f ║ %7.2f ║ %6.2f ║ %-7s ║%n",
                        s.getName(), s.getAverage(), s.getHighest(),
                        s.getLowest(), s.getLetterGrade());
                classTotal += s.getAverage(); count++;
                if (topStudent == null || s.getAverage() > topStudent.getAverage())
                    topStudent = s;
            }
        }

        System.out.println("╚═══════════════════╩════════╩═════════╩════════╩═════════╝");

        if (count > 0) {
            System.out.printf("  Class Average  : %.2f%n", classTotal / count);
            System.out.printf("  Top Student    : %s (%.2f)%n%n",
                    topStudent.getName(), topStudent.getAverage());
        } else {
            System.out.println("  No grades have been entered yet.\n");
        }
    }

    // ── Feature 5: Remove student ────────────────────────────────────────────
    private static void removeStudent() {
        if (students.isEmpty()) { System.out.println("No students registered yet.\n"); return; }

        System.out.print("Enter student name to remove: ");
        String name = scanner.nextLine().trim();
        Student s = findStudent(name);
        if (s == null) { System.out.println("⚠  Student not found.\n"); return; }

        students.remove(s);
        System.out.println("✔  Student '" + name + "' removed.\n");
    }

    // ── Helpers ──────────────────────────────────────────────────────────────
    private static Student findStudent(String name) {
        for (Student s : students)
            if (s.getName().equalsIgnoreCase(name)) return s;
        return null;
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try { int v = Integer.parseInt(scanner.nextLine().trim()); return v; }
        catch (NumberFormatException e) { return -1; }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("⚠  Please enter a valid number."); }
        }
    }
}
