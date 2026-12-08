/**
 * Main runs the demonstration.
 */
public class Main {
    public static void main(String[] args) {
        // The Student class is the blueprint; the new keyword creates objects.
        Student student1 = new Student("Alex", "Computer Science");
        Student student2 = new Student("Jordan", "Information Technology");

        // student1 and student2 are two separate objects of the same class.
        // Each object has its own name and major values.
        student1.introduce();
        student2.introduce();
    }
}
