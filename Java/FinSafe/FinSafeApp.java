import java.util.InputMismatchException;
import java.util.Scanner;

public class FinSafeApp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("\n ----- Welcome to FinSafe Digit Wallet ----- \n");
        
        System.out.print("Enter Account Holder Name: ");
        String username = sc.nextLine();

        System.out.print("Enter Inital Deposit Amount: ");
        double initalBalance = 0;
        
        try{
            initalBalance = sc.nextDouble();
        } catch (InputMismatchException e){
            System.out.println("Invalid input for balance.");
            sc.nextLine();
        }

        Account userAccount = new Account(username, initalBalance); 
        boolean active = true;

        while (active){
            try{
                System.out.println("\nFinSafe Application Operations ");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Mini-Statement");
                System.out.println("4. Exit Application");

                System.out.print("\nEnter Your Choice: ");
                int choice = sc.nextInt();

                switch (choice){
                    case 1:
                        System.out.print("\nAmount to Deposit: ");
                        userAccount.deposit(sc.nextDouble());
                        break;

                    case 2:
                        System.out.print("\nAmount to Withdraw: ");
                        userAccount.processTransaction(sc.nextDouble());
                        break;

                    case 3:
                        userAccount.printMiniStatement();
                        break;

                    case 4:
                        active = false;
                        System.out.println("Closing session... GoodBye");
                        break;

                    default:
                        System.out.println("Invalid option. Choose 1-4.");
                }
            } catch (InSufficientFundsException e){
                System.err.println("Failed: " + e.getMessage());
            } catch (IllegalArgumentException e){
                System.err.println("Validation Error: " + e.getMessage());
            } catch (InputMismatchException e){
                System.err.println("Fatal Error: Please enter numeric value");
                sc.nextLine();
            } catch (Exception e){
                System.err.println("System Error: An unexpected issue occurred");
            }
            System.out.println();
        }
        sc.close();
    }
}
