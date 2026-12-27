package Encapsulation;

class std {

    private int marks;

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid Marks");
        }
    }

    public int getMarks() {
        return marks;
    }
}

public class Student {

    public static void main(String[] args) {
        std s = new std();
        s.setMarks(85);
        s.setMarks(120);
        s.setMarks(-5);
        s.setMarks(100);
        System.out.println("Marks is: " + s.getMarks());
    }
}
