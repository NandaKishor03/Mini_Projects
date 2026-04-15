import java.util.ArrayList;
import java.util.List;

public class Account{
    private final String accountHolder;
    private double balance;
    private final List<Double> transactionHistory;
    private static final int MAX_HISTORY = 5;

    public Account(String accountHolder, double initalBalance){
        this.accountHolder = accountHolder;
        this.balance = initalBalance;
        this.transactionHistory = new ArrayList<>();
    }

    // Validation Logic
    public void processTransaction(double amount) throws InSufficientFundsException{
        // Rule: Negative Amount not allowed 
        if (amount <= 0){
            throw new IllegalArgumentException("Transaction amount must be positive. Received: " + amount);
        }

        // Rule: Validates against current balance
        if (amount > balance){
            throw new InSufficientFundsException(String.format("Transaction Failed: Attempted %.2f but only .2f avialable.", amount, balance));
        }

        // Logic: Exceute Transaction
        this.balance -= amount;
        logTransaction(amount);
        System.out.println("Successfully processed transaction: $" + amount);
    }

    public void deposit(double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
        System.out.println("Successfully deposited amount: $" + amount);
    }

    private void logTransaction(double amount){
        if (transactionHistory.size() >= MAX_HISTORY){
            transactionHistory.remove(0);
        }
        transactionHistory.add(amount);
    }

    public void printMiniStatement(){
        System.out.println("\n ----- FinSafe Mini-Statement ----- ");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: "+ String.format("%.2f", balance));
        System.out.println("-----------------------------------");
        System.out.println("Recent Transactions (Last " + MAX_HISTORY + "): ");

        if (transactionHistory.isEmpty()){
            System.out.println("No recent transaction history found");
        } else {
            for (int i = 0; i < transactionHistory.size(); i++){
                System.out.println((i + 1) + ". Spent: $" + transactionHistory.get(i));
            }
        }
        System.out.println("-----------------------------------\n");
    }
}