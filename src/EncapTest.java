public class EncapTest {
    // Step 1: Make the variable private
    private String name;

    // Step 2: Provide a public "getter" to read the value
    public String getName() {
        return name;
    }

    // Step 3: Provide a public "setter" to change the value
    public void setName(String newName) {
        name = newName;
    }

    public static void main(String[] args) {
        // Create an object of the class
        EncapTest encap = new EncapTest();

        // Set the name using the setter method
        encap.setName("James");

        // Get the name using the getter method
        System.out.println("Entered Name is " + encap.getName());
    }
}
