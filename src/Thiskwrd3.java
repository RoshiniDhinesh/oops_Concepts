public class Thiskwrd3 {
    void display(Thiskwrd3 obj) {
        System.out.println("Passed object: " + obj);
    }

    void callMethod() {
        this.display(this);  // Passing the current object to the method
    }

    @Override
    public String toString() {
        return "I am an object of class thiskwrd3";
    }

    public static void main(String[] args) {
        Thiskwrd3 obj = new Thiskwrd3();
        obj.callMethod();
    }
}
