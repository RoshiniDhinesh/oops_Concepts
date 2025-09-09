public class Thiskwrd {
    int id;
    String name;

    Thiskwrd(int id, String name) {
        this.id = id;  // Refers to the current class instance variable id
        this.name = name;  // Refers to the current class instance variable name
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {
        Thiskwrd s1 = new Thiskwrd(111, "Karan");
        Thiskwrd s2 = new Thiskwrd(222, "Aryan");
        s1.display();
        s2.display();
    }
}

