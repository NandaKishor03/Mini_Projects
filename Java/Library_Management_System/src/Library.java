import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;
    private ArrayList<Transaction> transactions;

    public Library(){
        books = new ArrayList<>();
        users = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
        System.out.println("Book added Successfully");
    }

    public void removeBook(int bookId){
        Book book = findBook(bookId);
        if (book != null){
            books.remove(book);
            System.out.println("Book removed Successfully");
        } else {
            System.out.println("Book not Found");
        }
    }

    public void updateBook(int bookId, String newTitle, String newAuthor){
        Book book = findBook(bookId);
        if (book != null){
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            System.out.println("Book updated Successfully");
        } else {
            System.out.println("Book not Found");
        }
    }

    public void registerUser(User user){
        users.add(user);
        System.out.println("User registered Successfully");
    }

    public void deleteUser(int userId){
        User user = findUser(userId);
        if (user != null){
            users.remove(user);
            System.out.println("User Successfully Deleted");
        } else {
            System.out.println("User not Registered");
        }
    }

    public void issueBook(int bookId, int userId){
        Book book = findBook(bookId);
        User user = findUser(userId);
        if (book != null && user != null && !book.getIsIssued()){
            book.setIsIssued(true);
            transactions.add(new Transaction(bookId, userId, LocalDate.now()));
            System.out.println("Book issued successfully");
        } else if (book == null){
            System.out.println("Book not found");
        } else if (user == null){
            System.out.println("User not found");
        } else {
            System.out.println("Book already issued");
        }
    }

    public void returnBook(int bookId, int userId){
        Book book = findBook(bookId);
        Transaction txn = findTransaction(bookId, userId);
        if (book != null && txn != null){
            book.setIsIssued(false);
            txn.setReturnDate(LocalDate.now());
            txn.calculateFine();
            System.out.println("Book returned Successfully");
            System.out.println("Fine amount: " + txn.getFine());
        } else {
            System.out.println("Invalid return request");
        }
    }

    public void searchBookByTitle(String title){
        boolean found = false;
        for (Book book : books){
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())){
                System.out.println("Book Found: " + book);
                found = true;
            }
        }
        if (!found){
            System.out.println("No book found with Title: " + title);
        }
    }

    public void searchBookByAuthor(String author){
        boolean found = false;
        for( Book book : books){
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())){
                System.out.println("Book Found: " + book);
            }
        }
        if (!found){
            System.out.println("No book found with Author: " + author);
        }
    }

    public void viewAllBooks(){
        if (books.isEmpty()){
            System.out.println("No books in Library");
        } else {
            for (Book book : books){
                System.out.println(book);
            }
        }
    }

    public void viewAllUsers(){
        if (users.isEmpty()){
            System.out.println("No Users Registered");
        } else {
            for (User user : users){
                System.out.println(user);
            }
        }
    }

    public void viewTransactions(){
        if (transactions.isEmpty()){
            System.out.println("No Transactions found");
        } else {
            for (Transaction txn : transactions){
                System.out.println(txn);
            }
        }
    }

    private Book findBook(int bookId){
        for (Book book : books){
            if (book.getId() == bookId){
                return book;
            }
        }
        return null;
    }

    private User findUser(int userId){
        for (User user : users){
            if (user.getId() == userId){
                return user;
            }
        }
        return null;
    }

    private Transaction findTransaction(int bookId, int userId){
        for (Transaction txn : transactions){
            if (txn.getBookId() == bookId && txn.getUserId() == userId && txn.getReturnDate() == null){
                return txn;
            }
        }
        return null;
    }
    
}
