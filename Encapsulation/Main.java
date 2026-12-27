package Encapsulation;

class Book {
    private String title;

    public void setTitle(String title){
       this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

public class Main{
    public static void main(String[] args) {
        Book b = new Book();
        b.setTitle("JAVA");
        b.getTitle();
        System.out.println("Book: " + b.getTitle());
    }
}
