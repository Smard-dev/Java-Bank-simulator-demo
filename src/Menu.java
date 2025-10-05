import Accounts.*;
import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in); // Scanner object

    // Main method to start the bank simulator
    public void startBankSimulator() {
        System.out.println("Welcome to the Simple Bank Simulator!");

        while (true) { // Loop for home menu sessions
            Account newAccount = createAccount();

            if (newAccount == null) {
                break; // Exit program
            }

            performAccountOperations(newAccount); // Go to operations menu
        }
        System.out.println("Thank you for using the Bank Simulator. Goodbye!");
    }

    // Display account types and create a new account object
    public Account createAccount() {
        System.out.println(
                "\n****************************************************\n"
                        + "  Choose your Account Type \n"
                        + "   1. Business Account\n"
                        + "   2. Savings Account\n"
                        + "   3. Current Account\n"
                        + "   4. Loan Account\n"
                        + "   5. Exit Program\n"
                        + "****************************************************"
        );
        System.out.print("Enter your choice: ");

        if (!scanner.hasNextInt()) { // Input validation
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume invalid input
            return createAccount();
        }
        int accountType = scanner.nextInt();

        if (accountType == 5) return null;
        if (accountType < 1 || accountType > 5) {
            System.out.println("Invalid choice. Please try again.");
            return createAccount();
        }

        // Get common account details
        System.out.print("Enter your account number: ");
        int id = scanner.nextInt();
        System.out.print("Enter your account name: ");
        String name = scanner.next();
        System.out.print("Enter your initial inventory: ");
        long inventory = scanner.nextLong();

        // Instantiate and return the correct account type
        switch(accountType) {
            case 1: return new BusinessAccount(id, name, inventory);
            case 2: return new SavingsAccount(id, name, inventory);
            case 3: return new CurrentAccount(id, name, inventory);
            case 4: return new LoanAccount(id, name, inventory);
            default: return null;
        }
    }

    // Operations menu loop (using Polymorphism with Account type)
    public void performAccountOperations(Account account) {

        while (true) { // Loop for repeated operations
            // Dynamic menu display
            System.out.println(
                    "\n===================================================="
                            + "\n  Account Operations for " + account.getName()
                            + " (Type: " + account.getClass().getSimpleName() + ")"
                            + "\n   1. Deposit"
                            + "\n   2. Withdrawal"
                            + "\n   3. Show Inventory"
                            + (account instanceof SavingsAccount ? "\n   4. Get Profit" : "")
                            + (account instanceof LoanAccount ? "\n   4. Apply for Loan" : "")
                            + (account instanceof LoanAccount ? "\n   5. Pay Installment" : "") // NEW OPTION
                            + "\n   0. Back to Home Menu"
                            + "\n===================================================="
            );
            System.out.print("Enter your operation choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue; // Skip to next loop iteration
            }
            int choice = scanner.nextInt();

            if (choice == 0) break; // Exit current account loop

            switch (choice) {
                case 1: // Deposit
                    System.out.print("Enter deposit amount: ");
                    long depositAmount = scanner.nextLong();
                    account.deposit(depositAmount);
                    System.out.println("Deposit successful.");
                    break;

                case 2: // Withdrawal
                    System.out.print("Enter withdrawal amount: ");
                    long withdrawAmount = scanner.nextLong();
                    account.withdraw(withdrawAmount);
                    break;

                case 3: // Inventory
                    account.showInventory();
                    break;

                case 4: // Special operations: Profit or Loan application
                    if (account instanceof SavingsAccount) {
                        ((SavingsAccount) account).profit();
                        System.out.println("Profit applied!");
                    } else if (account instanceof LoanAccount) {
                        System.out.print("Enter wanted loan amount: ");
                        long wantedLoan = scanner.nextLong();
                        ((LoanAccount) account).loan(wantedLoan);
                    } else {
                        System.out.println("Invalid choice for this account type.");
                    }
                    break;

                case 5: // Special operation: Pay Installment (Loan only)
                    if (account instanceof LoanAccount) {
                        ((LoanAccount) account).payments();
                        System.out.println("Installment paid successfully!");
                    } else {
                        System.out.println("Invalid choice for this account type.");
                    }
                    break;

                default:
                    System.out.println("Invalid operation choice. Please try again.");
                    break;
            }
        }
    }
}