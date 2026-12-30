
package Object;

import java.util.Objects;

class Student {

    String name;
    int age;

    // toString() method
    @Override
    public String toString() {

        // Returns the Student object's name and age as a String.
        return (name + " " + age);
    }

    // equals() method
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

    // hashCode() method

    /*
       Java does not automatically write this code inside our class.
       However, every class inherits a default hashCode() method
       from the Object class.

       We can override hashCode() to generate a hash code
       using the object's field values.

       Manual hashCode() implementation:

       @Override
       public int hashCode() {

           int result = 17;

           // Add age to the hash code calculation.
           result = result * 31 + age;

           // Add name's hash code.
           // name.hashCode() causes NullPointerException
           // if name is null.
           // So, we use the ternary operator to handle null.

           result = result * 31 +
                    ((name == null) ? 0 : name.hashCode());

           return result;
       }
    */

    @Override
    public int hashCode() {

        // Objects.hash() generates a hash code using name and age.
        // It also handles null values safely.
        return Objects.hash(name, age);
    }
}

public class H {

    public static void main(String[] args) {

        Student s1 = new Student();

        // Testing hashCode() with null name:
        // s1.name = null;

        // This is the String "null", not a null reference.
        // s1.name = "null";

        s1.name = "Ricky";
        s1.age = 23;

        Student s2 = new Student();
        s2.name = "Ricky";
        s2.age = 23;

        Student s3 = null;

        Integer i = 23;

        // Compare s1 and s2 using equals().
        System.out.println(s1.equals(s2));

        // Compare the hash codes of s1 and s2.
        System.out.println(s1.hashCode() == s2.hashCode());
    }
}


//Same code practice 


/* 
package Object;

import java.util.Objects;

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

    //  hashCode
/* 

ye jo code hai isko java khud se likh deta hai internaly

    @Override
    public int hashCode() {
        int result = 17;
        result = result * 31 + age;
    //    result = result * 31+name.hashCode();      // yaha pe name.hashCode tabhi work karega jb s1.name mai name(Ricky) likha rahega agr null likh dega to code chal jayega aur exception aa jayega 
    // iske liye use kare gay ternary operator
    
    result = result * 31 + ((name == null) ? 0: name.hashCode());
    
    
    return result;

    }
     */

/*      
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

}

public class H {

    public static void main(String[] args) {

        Student s1 = new Student();
        //  s1.name = "Ricky";              // hashCode k liye null kar raha hu 
        //  s1.name = "null";           // false return kiya 

        s1.name = "Ricky";
        s1.age = 23;

        Student s2 = new Student();
        s2.name = "Ricky";
        s2.age = 23;

        Student s3 = null;

        Integer i = 23;

        // Compare s1 with itself.
        System.out.println(s1.equals(s2));

        // hashCode()
        System.out.println(s1.hashCode() == s2.hashCode());
    }
}



*/