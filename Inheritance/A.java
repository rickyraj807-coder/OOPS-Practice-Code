/*
Reuse a Parent Method

Problem Description
A child class Cat extends an Animal class that already provides showName(String). Complete the subclass declaration, read an animal name, call the inherited method and print the child type. This uses exactly the inherited-method pattern demonstrated in the trainer-led Practice, but without storing private fields.

Input Format
One full line with the cat's name.

Output Format
First line: Animal: NAME. Second line: Type: Cat.

Constraints
Names contain 1–30 characters and may contain spaces.

Sample Input
Milo
Sample Output
Animal: Milo 
Type: Cat
1)
Sample Input

Milo
Sample Output

Animal: Milo
Type: Cat
 */
package Inheritance;

class B {

    void showName(String name) {
        System.out.println("Animal: " + name);
    }
}

class C extends B {

    void showType() {
        System.out.println("Type : Cat");
    }
}

public class A {

    public static void main(String[] args) {
        C c = new C();
        c.showName("Milo");
        c.showType();
    }
}
