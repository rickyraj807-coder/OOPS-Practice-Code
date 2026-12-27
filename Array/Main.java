import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] value = new int[size];

        for (int i = 0; i < value.length; i++) {
            value[i] = sc.nextInt();
        }

        System.out.println(value[0] + " " + value[value.length - 1]);
        sc.close();
    }
}