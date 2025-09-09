public class Thiskwrd4 {
    Thiskwrd4 getObject() {
        return this;  // Returning the current object
    }

    public static void main(String[] args) {
        Thiskwrd4 obj = new Thiskwrd4();
        System.out.println(obj.getObject());
    }
}
