
package Method;

class student {

    String name;
    int score;

    void displayProfile() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
    }
}

class Main {
    public static void main(String[] args) {

        student s = new student();

        s.name = "Ricky";
        s.score = 85;

        s.displayProfile();
    }
}
