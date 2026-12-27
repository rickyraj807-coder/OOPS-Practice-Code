package Encapsulation;

class Student {

    private String name;
    private int marks;

    // Setter for name
    public void setName(String newName) {
        name = newName;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for marks
    public void setMarks(int newMarks) {
        marks = newMarks;
    }

    // Getter for marks
    public int getMarks() {
        return marks;
    }
}

class std {

    public static void main(String[] args) {

        Student student = new Student();

        student.setName("Asha");
        student.setMarks(85);

        System.out.println(student.getName());
        System.out.println(student.getMarks());
    }
}
