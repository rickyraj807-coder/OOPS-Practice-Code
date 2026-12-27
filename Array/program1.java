import java.util.*;
public class program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array Size");
        int size = sc.nextInt();
        int [] marks = new int[size];
        for(int i = 0; i<marks.length; i++){
            System.out.println("Enter the marks of the students:" +(i+1));
            marks[i] = sc.nextInt();
        }
        for(int i= 0; i<marks.length;i++){
            System.out.println(marks[i]);
        }
    }
}
