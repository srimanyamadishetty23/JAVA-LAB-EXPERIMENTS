public class Course {
    // The title reference is an instance field of the Course object.
    private final String title;

    public Course(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
