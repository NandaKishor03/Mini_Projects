import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args){
        Library library = new Library(); 
        Scanner sc = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n ==== Library Management System ====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Update Book");
            System.out.println("4. Register User");
            System.out.println("5. Delete User");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. View All Books");
            System.out.println("9. View All Users");
            System.out.println("10. View All Transactions");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            int bookId;
            int userId;
            String title;
            String author;
            String newTitle;
            String newAuthor;
            String username;
            
            switch(choice){
                case 1:
                    System.out.print("\nEnter Book Id: ");
                    bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    title = sc.nextLine(); 
                    System.out.print("Enter Author Name: ");
                    author = sc.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    break;
                    
                case 2:
                    System.out.print("\nEnter Book Id to Remove Book: ");
                    bookId = sc.nextInt();
                    library.removeBook(bookId);
                    break;

                case 3:
                    System.out.print("\nEnter Book Id to Update Book: ");
                    bookId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new Book Title: ");
                    newTitle = sc.nextLine();
                    System.out.print("Enter new Author Name: ");
                    newAuthor = sc.nextLine();
                    library.updateBook(bookId, newTitle, newAuthor);
                    break;

                case 4:
                    System.out.print("\nEnter User Id: ");
                    userId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter User Name: ");
                    username = sc.nextLine();
                    LocalDate registerDate = LocalDate.now();
                    library.registerUser(new User(userId, username, registerDate));
                    break;

                case 5:
                    System.out.print("\nEnter User Id: ");
                    userId = sc.nextInt();
                    library.deleteUser(userId);
                    break;
                
                case 6:
                    System.out.print("\nEnter Book Id to Issue Book: ");
                    bookId = sc.nextInt();
                    System.out.print("Enter User Id to Issue Book: ");
                    userId = sc.nextInt();
                    library.issueBook(bookId, userId);
                    break;
                
                case 7:
                    System.out.print("\nEnter Book Id to Return Book: ");
                    bookId = sc.nextInt();
                    System.out.print("Enter USer Id to Return Book: ");
                    userId = sc.nextInt();
                    library.returnBook(bookId, userId);
                    break;

                case 8:
                    library.viewAllBooks();
                    break;

                case 9:
                    library.viewAllUsers();
                    break;

                case 10:
                    library.viewTransactions();
                    break;

                case 0:
                    System.out.println("Exiting... Thank you for Using Library Management System.");
                    break;

                default:
                    System.out.println("Invalid Choice. Please select a Vaild Option.");

            }

        } while(choice != 0);

        sc.close();
    }
}
