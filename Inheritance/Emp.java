package Inheritance;

class Employee {

    // Parent class variable
    String name = "Ricky";

    // Parent class method
    void showName() {
        System.out.println("Name: " + name);
    }
}

class Developer extends Employee {

    // Child class variable
    String language = "Java";

    // Child class method
    void showLanguage() {
        System.out.println("Language: " + language);
    }
}

class Emp {

    public static void main(String[] args) {

        // Creating child class object
        Developer dev = new Developer();

        // Calling inherited parent method
        dev.showName();

        // Calling child class method
        dev.showLanguage();
    }
}
