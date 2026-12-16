import java.util.Locale;

public class Student {
    private static final double MIN_GPA = 0.0;
    private static final double MAX_GPA = 4.0;
    private static final double HONORS_THRESHOLD = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }
    public String getId() {
        return id;
    }
    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }
    public int getCredits() {
        return credits;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }
    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id;
    }
    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }
        this.major = major;
    }
    public void setGpa(double gpa) {
        if (gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException("GPA must be between " + MIN_GPA + " and " + MAX_GPA + ".");
        }
        this.gpa = gpa;
    }
    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive.");
        }
        this.credits += c;
    }
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= HONORS_THRESHOLD;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                name, id, major, gpa, credits, isHonors() ? "yes" : "no");
    }
}