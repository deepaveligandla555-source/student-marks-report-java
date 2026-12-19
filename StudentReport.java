import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Console program: reads students, prints a report table, shows the topper
 * and lets the user search by roll number.
 */
public class StudentReport {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final String[] SUBJECTS = {"Sub1", "Sub2", "Sub3", "Sub4", "Sub5"};

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        int count = readIntInRange("Enter number of students: ", 1, 1000);

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Student " + i + " ---");
            students.add(readStudent(students));
        }

        printReport(students);
        printTopper(students);
        searchLoop(students);
        System.out.println("Goodbye!");
    }

    /** Reads one student's details with validation. */
    private static Student readStudent(List<Student> existing) {
        System.out.print("Name: ");
        String name = SCANNER.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Name cannot be empty. Try again: ");
            name = SCANNER.nextLine().trim();
        }

        int rollNumber;
        while (true) {
            rollNumber = readIntInRange("Roll number: ", 1, Integer.MAX_VALUE);
            if (findByRollNumber(existing, rollNumber) == null) {
                break;
            }
            System.out.println("Roll number already exists. Enter a different one.");
        }

        int[] marks = new int[Student.SUBJECT_COUNT];
        for (int i = 0; i < marks.length; i++) {
            marks[i] = readIntInRange("Marks in " + SUBJECTS[i] + " (0-100): ", 0, 100);
        }
        return new Student(name, rollNumber, marks);
    }

    /** Keeps asking until the user enters a whole number within [min, max]. */
    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a value between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void printReport(List<Student> students) {
        String line = "-".repeat(62);
        System.out.println("\n" + line);
        System.out.printf("%-6s %-18s %7s %12s %7s%n",
                "Roll", "Name", "Total", "Percentage", "Grade");
        System.out.println(line);
        for (Student s : students) {
            System.out.printf("%-6d %-18s %7d %11.2f%% %7s%n",
                    s.getRollNumber(), s.getName(), s.calculateTotal(),
                    s.calculatePercentage(), s.calculateGrade());
        }
        System.out.println(line);
    }

    private static void printTopper(List<Student> students) {
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }
        System.out.printf("Class topper: %s (Roll %d) with %d marks (%.2f%%)%n",
                topper.getName(), topper.getRollNumber(),
                topper.calculateTotal(), topper.calculatePercentage());
    }

    private static Student findByRollNumber(List<Student> students, int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null;
    }

    private static void searchLoop(List<Student> students) {
        while (true) {
            System.out.print("\nSearch by roll number (0 to exit): ");
            String line = SCANNER.nextLine().trim();
            int roll;
            try {
                roll = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            if (roll == 0) {
                return;
            }
            Student s = findByRollNumber(students, roll);
            if (s == null) {
                System.out.println("No student found with roll number " + roll + ".");
            } else {
                System.out.printf("Found: %s | Total: %d | %.2f%% | Grade %s%n",
                        s.getName(), s.calculateTotal(),
                        s.calculatePercentage(), s.calculateGrade());
            }
        }
    }
}
