public class Thiskwrd2 {
    void display() {
        System.out.println("Displaying Information.");
        print();  // Explicitly calling the current class method
    }

    void print() {
        System.out.println("This is the print method.");
    }

    public static void main(String[] args) {
        Thiskwrd2 obj = new Thiskwrd2();
        obj.display();
    }
}
