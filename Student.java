/**
 * Represents one student with a name, roll number and marks in 5 subjects.
 */
public class Student {
    public static final int SUBJECT_COUNT = 5;

    private final String name;
    private final int rollNumber;
    private final int[] marks;

    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone();
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public int[] getMarks() {
        return marks.clone();
    }

    /** Returns the sum of marks in all subjects. */
    public int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    /** Returns the percentage (total out of 100 per subject). */
    public double calculatePercentage() {
        return (double) calculateTotal() / SUBJECT_COUNT;
    }

    /** Returns the grade: A >= 90, B >= 75, C >= 60, D >= 40, otherwise F. */
    public String calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        }
        return "F";
    }
}
