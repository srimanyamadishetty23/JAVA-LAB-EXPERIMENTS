public class BookDemo {
    public static void main(String[] args) {
        // Object using the default constructor
        Book b1 = new Book();

        // Object using the parameterized constructor
        Book b2 = new Book("Java Programming", "James Gosling", 450.0);

        // Object using the overloaded constructor
        Book b3 = new Book("Python Basics", "Guido van Rossum");

        System.out.println("BOOK DETAILS");
        System.out.println("======================");

        b1.display();
        b2.display();
        b3.display();
    }
}
