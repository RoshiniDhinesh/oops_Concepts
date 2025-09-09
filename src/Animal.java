interface Animal {
    void sound();  // abstract method
    void eat();
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Dog barks");
    }

    public void eat() {
        System.out.println("Dog eats bones");
    }
}

class TestInterface {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound(); // Output: Dog barks
        d.eat();   // Output: Dog eats bones
    }
}

