package Interfaces;
interface IssueBook {
    void issue();
}

abstract class Library {
    abstract void showBook();
}

class Book extends Library implements IssueBook {
    private String bookName = "Java";

    void showBook() {
        System.out.println(bookName);
    }

    public void issue() {
        System.out.println("Book Issued");
    }
}

class librarydemo {
    public static void main(String[] args) {
        Book b = new Book();
        b.showBook();
        b.issue();
    }
}