package Object;

class Student{
    String name;
    int age;

    @Override
    public String toString() {
        return name + " " +age;
    }

}



public class M {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Ricky";
        s1.age= 23;
       // System.out.println(s1.name +" " +s1.age);

     //  System.out.println(s1.toString());   // give the hexadecemial form output

        System.out.println(s1.toString());
    }
}
