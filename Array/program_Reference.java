
import java.util.Scanner;

public class program_Reference {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array of size");

        int size = sc.nextInt();
        int[] marks = new int[size];      // marks reffernce is holding to the address of 100(size of giving the user )
       
        // refference 
        int[] score = marks;     // crating refference array type of name (score)  = score gove to me marks 
       // marks is also interger type and score is integer
       // score are reffernig to the marks 
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter the student marks: " + (i + 1));
            marks[i] = sc.nextInt();
        }
        for (int i = 0; i < score.length; i++) {
            System.out.print(score[i] + ",");
        }
        System.out.println();
    }
}
