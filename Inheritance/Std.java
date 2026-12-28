package Inheritance;

class Students {

    String name;
    int age;
    int rollno;

    void markAttandance() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("RollNo: " + rollno);
        System.out.println("Attandence Marked:");
    }
}

class EngineeringStudent extends Students {

    void labAttandance() {
        System.out.println("Lab Attended");
    }

}

public class Std {

    public static void main(String[] args) {
        EngineeringStudent es = new EngineeringStudent();

        es.name = "Ricky";
        es.age = 22;
        es.rollno = 101;

        
        es.markAttandance();
        es.labAttandance();
    }
}
