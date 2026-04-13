import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction {
    private static int transactionCounter = 1;
    private int transactionId;
    private int bookId;
    private int userId;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private long fine;

    public Transaction(int bookId, int userId, LocalDate issueDate){
        this.transactionId = transactionCounter++;
        this.userId = userId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.returnDate = null;
        this.fine = 0;
    }

    public void setReturnDate(LocalDate returnDate){
        this.returnDate = returnDate;
    }

    public void calculateFine(){
        if (returnDate != null){
            long daysLate = ChronoUnit.DAYS.between(issueDate, returnDate) - 14;
            fine = daysLate > 0 ? daysLate * 5 : 0; 
        }
    }
    
    public int getUserId(){ return userId; }
    public int getBookId(){ return bookId; }
    public LocalDate getReturnDate(){ return returnDate; }
    public long getFine(){ return fine;}

    public String toString(){
        return "TxnID: " + transactionId +
                " | UserID: " + userId +
                " | BookID: " + bookId +
                " | Issued: " + issueDate +
                " | Returned: " + (returnDate != null ? returnDate : "Not Returned") +
                " | Fine: " + fine;
    }

}
