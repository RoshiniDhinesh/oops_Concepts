class OverridingExample {
    void run() {
        System.out.println("Vehicle is running");
    }
}

class Bike2 extends OverridingExample {
    // Overriding the run method in the child class (Bike2)
    void run() {
        System.out.println("Bike is running safely");
    }

    public static void main(String[] args) {
        Bike2 obj = new Bike2();
        obj.run();  // Calls the overridden method in the Bike2 class
    }
}
