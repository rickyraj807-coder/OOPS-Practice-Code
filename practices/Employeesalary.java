package practices;

class Employeesalary {

    private final int employeeId;
    private String employeeName;
    private double basicSalary;
    private double bonus;

    Employeesalary(int id, String name, double salary) {

        employeeId = id;

        if (name != null && !name.trim().isEmpty()) {
            employeeName = name;
        }

        if (salary > 10000) {
            basicSalary = salary;
        }

        bonus = 0;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            employeeName = name;
        }
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double salary) {
        if (salary > 10000) {
            basicSalary = salary;
        }
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if (bonus >= 0) {
            this.bonus = bonus;
        }
    }
}

class Main {

    public static void main(String[] args) {

        Employeesalary emp = new Employeesalary(101, "Ricky", 25000);

        emp.setBonus(5000);

        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.println("Basic Salary: " + emp.getBasicSalary());
        System.out.println("Bonus: " + emp.getBonus());
    }
}
