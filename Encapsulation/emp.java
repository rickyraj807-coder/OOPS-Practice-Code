package Encapsulation;
class Employee{
    private String name;
    private int age;

    // constructor initialize

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
        
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }


    
}


public class emp {
    public static void main(String[] args) {
        Employee e = new Employee(null, 0);
        e.setName("Ricky");
        e.setAge(22);
        System.out.println("Name: " + e.getName());
        System.out.println("Age: " + e.getAge());
    }
}
