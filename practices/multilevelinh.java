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

class C extends B {

    void showC() {
        System.out.println("class c");
    }
}

public class multilevelinh {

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
        b.showB();

         /*c class k object ke thorw  a class ke method ko call karwa raha hu 
        aur b class aur c class ke method ko bhi  */
    }
}
