public class Main {

    public static void main(String[] args) {

        Student[] students = {
                new Student("Aziza Bissimbayeva", "261698", "Big Data Analysis"),
                new Student("Mariya Molokova", "261591", "Big Data Analysis"),
                new Student("Olzhas Tolen", "261691", "Software Engineering"),
                new Student("Adema Bissimbay", "261592", "Software Engineering"),
                new Student("Maksat Ibragimov", "261495", "Smart Technologies")
        };

        students[0].updateGPA(3.0);
        students[0].addCredits(30);

        students[1].updateGPA(3.6);
        students[1].addCredits(45);

        students[2].updateGPA(3.8);
        students[2].addCredits(60);

        students[3].updateGPA(3.5);
        students[3].addCredits(40);

        students[4].updateGPA(2.9);
        students[4].addCredits(25);

        System.out.println("===== All Students =====");
        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\n===== Course =====");
        Course course = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        System.out.println(course);

        System.out.println("\nHighest-credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println("\n===== Array Processing =====");
        System.out.println("Top student (highest GPA): " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        System.out.println("\n===== Getters and Setters =====");

        Student s = students[4];
        System.out.println("Scenario: " + s.getName() + " transfers to Software Engineering, credits are recalculated.");
        System.out.println("Before: id=" + s.getId() + ", major=" + s.getMajor() + ", credits=" + s.getCredits());
        s.setMajor("Software Engineering");
        s.setCredits(35);
        System.out.println("After:  id=" + s.getId() + ", major=" + s.getMajor() + ", credits=" + s.getCredits());

        // Scenario: the course title is updated
        System.out.println("\nScenario: the course title is updated.");
        System.out.println("Before: " + course.getCourseName() + " (instructor: " + course.getInstructor() + ")");
        course.setCourseName("Object-Oriented Programming in Java");
        System.out.println("After:  " + course.getCourseName() + " (instructor: " + course.getInstructor() + ")");

        // ===== 7. Error handling demo =====
        System.out.println("\n===== Error Handling =====");
        course.addStudent(students[0], 10);   // invalid index
        try {
            students[1].updateGPA(5.0);        // invalid GPA
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            students[2].addCredits(-10);       // invalid credits
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }


    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
