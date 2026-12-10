package system_desing;

/**
 * Represents a course with a limited number of students.
 */
public class Course {
    private String courseName;
    private int capacity;
    private Student[] students;
    private int studentCount = 0;

    /**
     * Creates a course with the given name and capacity.
     *
     * @param courseName the name of the course
     * @param capacity the maximum number of students
     */
    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        students = new Student[capacity];
    }

    /**
     * Adds a student if the ID is unique in this course and space is available.
     *
     * @param student the student to enroll
     */
    void addStudent(Student student) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println("Student ID " + student.getId()
                        + " already exists in " + courseName + ".");
                return;
            }
        }

        if (studentCount >= capacity) {
            System.out.println(courseName + " is full.");
            return;
        }

        students[studentCount] = student;
        studentCount++;
    }

    /**
     * Prints the course name and all enrolled students.
     */
    public void showStudents() {
        System.out.println("Course: " + courseName);

        for (int i = 0; i < studentCount; i++) {
            System.out.println(students[i].getId() + " - "
                    + students[i].getName());
        }
        System.out.println();
    }
}
