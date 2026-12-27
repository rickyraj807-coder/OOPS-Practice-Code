package Encapsulation;

// Creating a class named Book
class Book {

    // Private instance variables
    // These variables cannot be accessed directly outside this class
    private int bookNumber;
    private String title;

    // Constructor: Initializes bookNumber and title when an object is created
    Book(int bookNumber, String title) {

        // this.bookNumber refers to the current object's variable
        // bookNumber refers to the constructor parameter
        this.bookNumber = bookNumber;

        // Assigning the received title to the current object's title variable
        this.title = title;
    }

    // Getter method: Returns the value of bookNumber
    public int getBookNumber() {

        // Returning the private variable value
        return bookNumber;
    }

    // Getter method: Returns the value of title
    public String getTitle() {

        // Returning the private variable value
        return title;
    }

    // Setter method: Updates the title variable
    // newTitle receives the new title as an argument
    public void setTitle(String newTitle) {

        // Updating the current object's title
        this.title = newTitle;
    }
}

// Main class: Contains the main method
class Books {

    // Program execution starts from the main method
    public static void main(String[] args) {

        // Creating a Book object and passing values to the constructor
        Book book = new Book(101, "Java Basics");

        // Calling getter to retrieve and print book number
        System.out.println(book.getBookNumber());

        // Calling getter to retrieve and print book title
        System.out.println(book.getTitle());

        // Calling setter to update the existing book title
        book.setTitle("Advanced Java");

        // Calling getter again to print the updated title
        System.out.println(book.getTitle());
    }
}
