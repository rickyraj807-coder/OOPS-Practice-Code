
package Object;

class Student {

    String name;
    int age;

    @Override
    public String toString() {
        // Returns the Student object's name and age as a String.
        return (name + " " + age);
    }

    @Override
    public boolean equals(Object obj) {

        // Check whether both references point to the same object.
        // If yes, return true.
        if (this == obj) {
            return true;
        }

        // Check whether the passed object is null.
        // If null, return false.
        if (obj == null) {
            return false;
        }

        // Check whether both objects belong to the same class.
        // If the classes are different, return false.
        // This check prevents ClassCastException during typecasting.
        if (obj.getClass() != this.getClass()) {
            return false;
        }

        // Typecast the Object reference into a Student reference.
        Student s = (Student) obj;

        // Compare the name and age of both Student objects.
        // Return true if both values are equal; otherwise, false.
        return this.name == s.name && this.age == s.age;
    }
}

public class E {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Ricky";
        s1.age = 23;

        Student s2 = new Student();
        s2.name = "Ricky";
        s2.age = 23;

        Student s3 = null;

        Integer i = 23;

        // Compare s1 with itself.
        System.out.println(s1.equals(s1));
    }
}

// Definition:
// The equals() method is inherited from the Object class.
// By default, it compares object references.
// We can override it to compare the actual values of two objects.
// It returns true if both objects are equal; otherwise, false.