package javafullstack;

// Parent class
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

// Child class (Overriding)
class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class
public class MethodOverriding {

    public static void main(String[] args) {

        Dog ad = new Dog();   // correct object creation
        ad.sound();           // method call
    }
}