package Inheritance;

// Parent class
class Animal {
    public void heart() {
        System.out.println("We have heart");
    }
}

// Child of Animal
class Mammal extends Animal {
    public void MammaryGlands() {
        System.out.println("We have Mammary glands!");
    }
}

// Another child of Animal
class Reptile extends Animal {
    public void Hiss() {
        System.out.println("Hiss Hiss!!");
    }
}

// Dog is a child of Mammal, and grandchild of Animal
class dog extends Mammal {
    public void bark() {
        System.out.println("Dogs bark Bow Bow!");
    }

    public static void main(String[] args) {
        dog d = new dog();
        d.bark();            // Dog's own method
        d.MammaryGlands();   // Inherited from Mammal
        d.heart();           // Inherited from Animal
    }
}
