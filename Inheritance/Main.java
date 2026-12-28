
package Inheritance;

// Parent class
class Father {

    String name = "Raj";

    void eat() {
        System.out.println("Father is eating");
    }

    void walk() {
        System.out.println("Father is walking");
    }
}

// Child class
class Son extends Father {

    void play() {
        System.out.println("Son is playing");
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating Son object
        Son s = new Son();

        // Accessing Parent class variable
        System.out.println("Name: " + s.name);

        // Accessing Parent class methods
        s.eat();
        s.walk();

        // Accessing Child class method
        s.play();
    }
}
