package Encapsulation;

class BookPractice {

    private int bookNumber;
    private String title;

    // Constructor
    public BookPractice(int bookNumber, String title) {
        this.bookNumber = bookNumber;
        this.title = title;
    }

    // Getter
    public int getBookNumber() {
        return bookNumber;
    }

    public String getTitle() {
        return title;
    }

    // Setter
    public void setTitle(String newTitle) {
        this.title = newTitle;
    }
}

public class usingconst {

    public static void main(String[] args) {

        BookPractice book = new BookPractice(101, "Java Basics");

        System.out.println(book.getBookNumber());
        System.out.println(book.getTitle());

        book.setTitle("Advanced Java");

        System.out.println(book.getTitle());
    }
}