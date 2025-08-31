import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Library library = new Library();
        // LibraryManagement libraryManagement = new LibraryManagement();
        // Scanner sc = new Scanner(System.in);
        // int choice = -1;

        // while (choice != 9) {
        // System.out.println("\nLibrary Management System");
        // System.out.println("1.Add book");
        // System.out.println("2.View books");
        // System.out.println("3.Count books");
        // System.out.println("4.Search Book");
        // System.out.println("5.Borrow Book");
        // System.out.println("6.Return Book");
        // System.out.println("7.Add user");
        // System.out.println("8.Find user");
        // System.out.println("9.Exit...");
        // System.out.println("Enter choice");
        // String line = sc.nextLine();

        // choice = Integer.parseInt(line);
        // switch (choice) {
        // case 1: {
        // System.out.println("Enter book id ");
        // int id = Integer.parseInt(sc.nextLine().trim());

        // System.out.println("Enter book title");
        // String title = sc.nextLine().trim();

        // System.out.println("Enter book auhor name");
        // String author = sc.nextLine().trim();

        // library.addBook(new Book(id, title, author));
        // break;
        // }

        // case 2: {
        // library.viewBook();
        // break;
        // }

        // case 3: {
        // library.count();
        // break;
        // }

        // case 4: {
        // System.out.println("Enter book title");
        // String title = sc.nextLine().trim();

        // System.out.println("Enter book auhor name");
        // String author = sc.nextLine().trim();
        // library.searchBook(title, author);
        // break;
        // }
        // case 5: {
        // System.out.print("Enter book title to borrow: ");
        // String title = sc.nextLine();
        // library.borrowBook(title);
        // break;
        // }
        // case 6: {
        // System.out.print("Enter book title to return: ");
        // String title = sc.nextLine();
        // library.returnBook(title);
        // break;
        // }
        // case 7: {
        // System.out.print("Enter name: ");
        // String name = sc.nextLine();
        // libraryManagement.addUser(new User(name));
        // break;
        // }
        // case 8: {
        // System.out.print("Enter name: ");
        // String name = sc.nextLine();
        // libraryManagement.findUser(name);
        // break;
        // }
        // default:
        // System.out.println("Invalid choice");
        // break;
        // }
        // }
        // sc.close();

        LibraryManagement libraryManagement = new LibraryManagement();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 9) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add book");
            System.out.println("2. View books");
            System.out.println("3. Count books");
            System.out.println("4. Search Book");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Add user");
            System.out.println("8. Find user");
            System.out.println("9. Exit...");
            System.out.print("Enter choice: ");

            String line = sc.nextLine();
            choice = Integer.parseInt(line);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter book id: ");
                    int id = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Enter book title: ");
                    String title = sc.nextLine().trim();

                    System.out.print("Enter book author name: ");
                    String author = sc.nextLine().trim();

                    libraryManagement.getLibrary().addBook(new Book(id, title, author));
                }

                case 2 -> libraryManagement.getLibrary().viewBook();

                case 3 -> System.out.println("Total books: " + libraryManagement.getLibrary().count());

                case 4 -> {
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine().trim();

                    System.out.print("Enter book author name: ");
                    String author = sc.nextLine().trim();
                    libraryManagement.getLibrary().searchBook(title, author);
                }

                case 5 -> {
                    System.out.print("Enter book title to borrow: ");
                    String title = sc.nextLine();

                    System.out.print("Enter user name to borrow: ");
                    String useName = sc.nextLine();

                    libraryManagement.borrowBook(useName,title);
                }

                case 6 -> {
                    System.out.print("Enter user name: ");
                    String userName = sc.nextLine();

                    System.out.print("Enter book title to return: ");
                    String title = sc.nextLine();
                    
                    libraryManagement.returnBook(userName, title);
                }

                case 7 -> {
                    System.out.print("Enter user name: ");
                    String name = sc.nextLine();
                    libraryManagement.addUser(new User(name));
                }

                case 8 -> {
                    System.out.print("Enter user name: ");
                    String name = sc.nextLine();
                    User user = libraryManagement.findUser(name);
                    if (user != null) {
                        user.displayBorrowedBooks();
                    } else {
                        System.out.println("User not found!");
                    }
                }

                case 9 -> System.out.println("Exiting...");

                default -> System.out.println("Invalid choice");
            }
        }

        sc.close();

    }
}