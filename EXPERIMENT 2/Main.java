public class Main {
    public static void main(String[] args) {
        // 'course' is a local reference in the main() stack frame.
        // The Course object itself is created on the heap.
        Course course = new Course("Java Programming");

        // Each 'student' variable is a local reference in the main() stack frame.
        // Each Student object is created on the heap.
        Student student1 = new Student("Ananya", 101, course);
        Student student2 = new Student("Rahul", 102, course);

        System.out.println("=== JVM STACK AND HEAP DEMONSTRATION ===");
        System.out.println("Two Student objects share one Course object.\n");

        displayStudent(student1);
        displayStudent(student2);

        System.out.println("\n=== OBJECT REFERENCE CHECK ===");
        System.out.println("student1 and student2 are different Student objects: "
                + (student1 != student2));
        System.out.println("Both students refer to the same Course object: "
                + (student1.getCourse() == student2.getCourse()));

        // When main() finishes, its stack frame is removed.
        // Objects with no remaining reachable references may later be
        // reclaimed by the JVM garbage collector.
    }

    private static void displayStudent(Student student) {
        // 'student' is a parameter reference in this method's stack frame.
        // It refers to a Student object on the heap.
        System.out.println("Student: " + student.getName());
        System.out.println("ID: " + student.getId());
        System.out.println("Course: " + student.getCourse().getTitle());
        System.out.println();
    }
}
