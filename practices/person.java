package practices;
class person {

    void display() {
        System.out.println("i am studing");
    }
}

class Student extends person {

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}