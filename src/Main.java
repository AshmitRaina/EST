/*
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}


class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}


public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.eat();   // Inherited method
        myDog.bark();  // Dog's own method
    }
}*/


// Base class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Intermediate class
class Cat extends Animal {
    void meow() {
        System.out.println("The cat meows.");
    }
}

// Derived class
class Dog extends Cat {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.eat();   // Inherited from Animal
        myDog.meow();  // Inherited from Cat
        myDog.bark();  // Dog's own method
    }
}