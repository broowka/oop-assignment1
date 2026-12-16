import java.util.Locale;

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive.");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }
    public String getInstructor() {
        return instructor;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-" + (students.length - 1) + ").");
            return false;
        }
        students[index] = s;
        return true;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course: ").append(courseName)
                .append(" | Instructor: ").append(instructor)
                .append(" | Capacity: ").append(students.length)
                .append("\n");
        for (int i = 0; i < students.length; i++) {
            sb.append("  [").append(i).append("] ")
                    .append(students[i] == null ? "(empty)" : students[i].toString())
                    .append("\n");
        }
        sb.append(String.format(Locale.US, "  Average GPA: %.2f", courseAverageGPA()));
        return sb.toString();
    }
}