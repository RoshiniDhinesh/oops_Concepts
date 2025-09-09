class Bike4 {
    int speed = 50;  // Parent class variable
}

class superkwrd extends Bike4 {  // Child class
    int speed = 100;  // Child class variable

    void display() {
        System.out.println(super.speed);  // Accessing parent class variable using super
    }

    public static void main(String args[]) {
        superkwrd b = new superkwrd();  // Creating child class object
        b.display();  // Calling the display method
    }
}
