class Vehicle {
    int speed = 50;  // Parent class variable

    Vehicle() {
        System.out.println("Vehicle constructor");
    }

    void display() {
        System.out.println("Vehicle speed: " + speed);
    }
}

class Bike5 extends Vehicle {  // Child class
    int speed = 100;  // Child class variable

    Bike5() {
        super();  // Calling the parent class constructor
        System.out.println("Bike constructor");
    }

    void display() {
        super.display();  // Calling the parent class display method
        System.out.println("Bike speed: " + speed);
    }

    public static void main(String[] args) {
        Bike5 b = new Bike5();  // Creating an object of the child class
        b.display();  // Calling the display method
    }
}
