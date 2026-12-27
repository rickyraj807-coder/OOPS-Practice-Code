class Registration {
    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException("Minimum age is 18");
        }
        System.out.println("Registration allowed");
    }
}

class Main {
    public static void main(String[] args) {
        try {
            Registration.checkAge(16);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Completed");
    }
}