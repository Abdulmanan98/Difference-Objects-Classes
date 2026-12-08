/**
 * Student is a class: a blueprint describing the data and behavior
 * that every Student object will have.
 */
public class Student {
    // Instance fields: each Student object gets its own values.
    private String name;
    private String major;

    // Constructor: initializes a new Student object.
    public Student(String name, String major) {
        this.name = name;
        this.major = major;
    }

    // Instance method: behavior that a Student object can perform.
    public void introduce() {
        System.out.println("My name is " + name + " and my major is " + major + ".");
    }
}
