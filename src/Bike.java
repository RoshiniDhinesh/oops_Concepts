final class Bike {  // Final class
    void display() {
        System.out.println("This is a bike.");
    }
}

// Uncommenting the next class will cause an error
// class SportsBike extends Bike {  // This will throw an error because Bike is final
//     void display() {
//         System.out.println("This is a sports bike.");
//     }
// }

class FinalClassExample {
    public static void main(String[] args) {
        Bike b = new Bike();
        b.display();  // Calling the method from final class
    }
}

