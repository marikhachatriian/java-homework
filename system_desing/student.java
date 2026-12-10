package system_desing;

/**
 * Represents a student with a name and an ID.
 */
public class Student {
    private String name;
    private int id;

    /**
     * Creates a student with the given name and ID.
     *
     * @param name the name of the student
     * @param id the ID of the student
     */
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    /**
     * Enrolls this student in the given course.
     *
     * @param course the course to enroll in
     */
    public void enroll(Course course) {
        course.addStudent(this);
    }
}
