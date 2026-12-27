package practices;
class Person {
    void display() {
        System.out.println("I am a person");
    }
}

class Student extends Person {
}

public class pers {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
