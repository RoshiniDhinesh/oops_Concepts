
public class Constructors {
    String name;

    // Default constructor
    public Constructors() {
        System.out.println("This is default constructor");
    }

    // Parameterized constructor
    public Constructors(String nm) {
        name = nm;
        System.out.println("This is constructor with Parameter Name " + name);
    }

    public static void main(String[] args) {
        Constructors c1 = new Constructors();           // Default constructor called
        Constructors c2 = new Constructors("Anjali");   // Parameterized constructor called
    }
}
