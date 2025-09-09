public class Thiskwrd1 {
    int id;
    String name;

    Thiskwrd1() {
        this(0, "Unknown");  // Calling the other constructor using this()
    }

    Thiskwrd1(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {
        Thiskwrd1 s1 = new Thiskwrd1();  // Using default constructor
        Thiskwrd1 s2 = new Thiskwrd1(222, "Aryan");  // Using parameterized constructor
        s1.display();
        s2.display();
    }
}
