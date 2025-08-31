import java.util.ArrayList;
import java.util.List;

public class LibraryManagement {
    private Library library;
    private List<User> users;

    public LibraryManagement() {
        library = new Library();
        users = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println(user.getName() + " added as a library user.");
    }

    public User findUser(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                return user;
            }
        }

        return null;
    }

    public Library getLibrary() {
        return library;
    }

    public void borrowBook(String userName, String title) {
        User user = findUser(userName);
        if (user == null) {
            System.out.println("User doen't exists");
            return;
        }

        for (Book book : library.getBooks()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    user.borrowBook(book); // add to user’s list
                    System.out.println(userName + " borrowed the book " + title);
                } else {
                    System.out.println(title + " is not available.");
                }
                return;
            }
        }
        System.out.println(title + " not found in the library.");
    }

    public void returnBook(String userName, String title) {
        User user = findUser(userName);
        if (user == null) {
            System.out.println("User doen't exists");
            return;
        }

        for (Book book : library.getBooks()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.setAvailable(true);
                user.returnBook(book);
                System.out.println(userName + " returned the book " + title);
                return;
            }
        }
        System.out.println(userName + " did not borrow " + title);

    }
}
