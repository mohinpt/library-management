import java.util.ArrayList;
import java.util.List;

public class Library {
    public List<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Already a book is existed with the id " + book.getId());
                return false;
            }
        }

        books.add(book);
        System.out.println("Book is successfully added");
        return true;
    }

    public void searchBook(String title, String author) {
        for (Book b : books) {
            if (b.getTitle() == title && b.getAuthor() == author) {
                System.out.println(String.format("A book with %s and %s is present", title, author));
                System.out.println(b);
            }
        }

        System.out.println(String.format("No book is found with %s and %s", title, author));

    }

    public void viewBook() {
        if (books.isEmpty()) {
            System.out.println("No books in libray");
            return;
        }

        for (Book b : books) {
            System.out.println(b);
        }
    }

    public int count() {
        return books.size();
    }

    public void borrowBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                if (b.isAvailable()) {
                    b.setAvailable(false);
                    System.out.println("You borrowed the book " + title);
                } else {
                    System.out.println("the book is not available");
                }
                return;
            }
        }
        System.out.println(title + " not found in the library.");
    }

    public void returnBook(String title) {
        for (Book b : books) {
            // using id property
            // if (b.getId() == id) {
            // if (b.isAvailable()) {
            // System.out.println("This book was not borrowed.");
            // } else {
            // b.setAvailable(true);
            // System.out.println("Book returned successfully.");
            // }
            // return;

            if (b.getTitle().equalsIgnoreCase(title)) {
                b.setAvailable(true);
                System.out.println("You returned " + title);
                return;
            }
        }

        System.out.println(title + " does not belong to this library.");
    }

    public List<Book> getBooks(){
        return books;
    }
}
