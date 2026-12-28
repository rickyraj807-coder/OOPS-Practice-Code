
import java.util.Scanner;
class Learner {
    String name ;
    int rollNo;
    Learner(String name, int rollNo){
        this.name = name;
        this.rollNo =rollNo; 
    }
    void showResult(){
        System.out.println("Name: " + name + " " +rollNo);
    }
}
public class Main{
    public static void main(String[] args) {
        System.out.println("Enter your name");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("Enter your RollNo");
        int rollNo = sc.nextInt();
        Learner l = new Learner(name, rollNo);
        l.showResult();
        
        
    }
}
