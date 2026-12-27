package practices;

class Employee {

    String name;
    int salary;

    void display() {
        System.out.println("Name is: " + name);
        System.out.println("Salary is: " + salary);
    }
}

class Manager extends Employee {
}

public class employeeTest {

    public static void main(String[] args) {
        Manager m = new Manager();

        m.name = "Ricky";
        m.salary = 50000;

        m.display();
    }
}
