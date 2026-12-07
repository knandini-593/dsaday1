
class Book {
    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    Book(int id, String name, String author) {
        bookId = id;
        bookName = name;
        this.author = author;
        issued = false;
    }

    void issueBook() {
        if (!issued) {
            issued = true;
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book already issued");
        }
    }

    void returnBook() {
        if (issued) {
            issued = false;
            System.out.println("Book returned successfully");
        } else {
            System.out.println("Book was not issued");
        }
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }
}

class Library {
    public static void main(String[] args) {
        Book b = new Book(101, "Java Programming", "James");

        b.display();
        b.issueBook();
        b.display();
        b.returnBook();
        b.display();
    }
}
