package practices;
class A {

    void showA() {
        System.out.println("class a");
    }
}

class B extends A {

    void showB() {
        System.out.println("class b");
    }
}

class C extends A {

    void showC() {
        System.out.println("class c");
    }
}

public class hierarchical {

    public static void main(String[] args) {
        A a = new A();
        a.showA();
        // b.showB();
        //c.showC();

        System.out.println("___________________");
        B b = new B();
        b.showB();
        // c.showC();
        a.showA();

        System.out.println("____________________");
        C c = new C(); 
        c.showC();
        a.showA();
       // b.showB();

        
    }
}
