class Vehicle1 {
    final void startEngine() {  // Final method
        System.out.println("Engine started!");
    }
}

class Car extends Vehicle1 {
//     Uncommenting the next method will cause an error
//     void startEngine() {  // This will throw an error because startEngine() is final
//         System.out.println("Car engine started!");
//     }
}

class FinalMethodExample {
    public static void main(String[] args) {
        Vehicle1 v = new Vehicle1();
        v.startEngine();  // Calling the final method
    }
}
