package practices;

class A {

    void methodA() {
        System.out.println("Class A");
    }
}

class B extends A {

    void methodB() {
        System.out.println("Class B");
    }
}

class C extends B {

    void methodC() {
        System.out.println("Class c");
    }
}

public class practice {

    public static void main(String[] args) {
        B b = new B();
        b.methodA();
        System.out.println("-----------------");
        C c = new C();
        c.methodA();
        c.methodB();
        c.methodC();
    }
}
