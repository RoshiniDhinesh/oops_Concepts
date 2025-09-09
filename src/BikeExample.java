abstract class BikeExample {
    // Abstract method (does not have a body)
    abstract void run();
}

class Honda4 extends BikeExample {
    // Provide implementation for the abstract method
    void run() {
        System.out.println("Running safely..");
    }

    public static void main(String args[]) {
        // Create an object of the Honda4 class
        BikeExample obj = new Honda4();
        obj.run();  // Calls the run method implemented in Honda4
    }
}
