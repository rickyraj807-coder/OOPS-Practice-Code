package practices;

class Animal {

    void sound() {
        System.out.println("Animal make a Sound : ");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }

}

class Cat extends Animal {
    @Override

    void sound() {
        System.out.println("Cat meows");
    }

}

class Cow extends Animal {
    @Override

    void sound() {
        System.out.println("Cow moos");
    }

}

public class animalSound {

    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        System.out.println("------------");
        Cat c = new Cat();
        c.sound();
        System.out.println("----------");
        Cow c1 = new Cow();
        c1.sound();
    }
}



/*
The @Override annotation is not compulsory in Java,
but it is recommended because it helps the compiler detect mistakes
when overriding a method.

*/