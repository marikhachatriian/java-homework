package system_desing;

/**
 * Demonstrates student enrollment in two courses.
 */
public class Task2 {

    /**
     * Creates six students and enrolls them in two courses.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Student s1 = new Student("Anna", 1);
        Student s2 = new Student("Mari", 2);
        Student s3 = new Student("John", 3);
        Student s4 = new Student("David", 4);
        Student s5 = new Student("Emma", 5);
        Student s6 = new Student("Mike", 6);

        Course java = new Course("Java", 4);
        Course math = new Course("Mathematics", 4);

        s1.enroll(java);
        s2.enroll(java);
        s3.enroll(java);
        s4.enroll(java);

        s3.enroll(math);
        s4.enroll(math);
        s5.enroll(math);
        s6.enroll(math);

        // Try to enroll the same student twice in one course.
        s1.enroll(java);

        java.showStudents();
        math.showStudents();
    }
}
