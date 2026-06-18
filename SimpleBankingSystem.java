/**
 * Simple Banking System in Java - Demonstrating OOP Concepts
 * 
 * This program implements a basic banking system using Object-Oriented Programming principles:
 * Encapsulation, Inheritance, and Polymorphism.
 * 
 * @author Grok
 * @version 1.0
 */
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Base class representing a Bank Account.
 * Demonstrates Encapsulation with private fields and public methods.
 */
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double accountBalance;

    /**
     * Constructor to create a new Bank Account.
     * 
     * @param accountNumber  Unique account identifier
     * @param accountHolder  Name of the account holder
     * @param initialBalance Initial balance (must be non-negative)
     */
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountBalance = initialBalance > 0 ? initialBalance : 0;
    }

    /**
     * Returns the account number.
     * @return account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Returns the account holder's name.
     * @return account holder name
     */
    public String getAccountHolder() {
        return accountHolder;
    }

    /**
     * Returns the current account balance.
     * @return current balance
     */
    public double getAccountBalance() {
        return accountBalance;
    }

    /**
     * Deposits money into the account.
     * 
     * @param amount Amount to deposit (must be positive)
     */
    public void deposit(double amount) {
        if (amount > 0) {
            accountBalance += amount;
            System.out.println("₹" + amount + " deposited successfully. New balance: ₹" + accountBalance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    /**
     * Withdraws money from the account if sufficient balance is available.
     * 
     * @param amount Amount to withdraw
     * @return true if withdrawal successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully. New balance: ₹" + accountBalance);
            return true;
        } else {
            System.out.println("Insufficient balance or invalid amount!");
            return false;
        }
    }

    /**
     * Displays detailed account information.
     */
    public void displayAccountInfo() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₹" + accountBalance);
        System.out.println("-----------------------");
    }
}

/**
 * Savings Account class that inherits from BankAccount.
 * Adds interest calculation functionality.
 */
class SavingsAccount extends BankAccount {
    private double interestRate;

    /**
     * Constructor for Savings Account.
     * 
     * @param accountNumber  Unique account identifier
     * @param accountHolder  Name of the account holder
     * @param initialBalance Initial balance
     * @param interestRate   Annual interest rate in percentage
     */
    public SavingsAccount(String accountNumber, String accountHolder, 
                         double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    /**
     * Calculates and adds interest to the account balance.
     */
    public void addInterest() {
        double interest = getAccountBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Interest added: ₹" + interest);
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Account Type: Savings");
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

/**
 * Bank class that manages multiple bank accounts.
 * Demonstrates composition and account management.
 */
class Bank {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    /**
     * Adds a new account to the bank.
     * 
     * @param account The BankAccount to add
     */
    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("Account created successfully! Account Number: " + account.getAccountNumber());
    }

    /**
     * Finds an account by account number.
     * 
     * @param accountNumber The account number to search for
     * @return BankAccount if found, null otherwise
     */
    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    /**
     * Displays information for all accounts in the bank.
     */
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }
        System.out.println("\n=== All Bank Accounts ===");
        for (BankAccount acc : accounts) {
            acc.displayAccountInfo();
        }
    }
}

/**
 * Main class containing the entry point and user interface.
 */
public class SimpleBankingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        String choice;

        System.out.println("=== Welcome to Simple Banking System ===");

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Add Interest (Savings Account)");
            System.out.println("6. Display All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createAccount(bank, scanner);
                    break;
                case "2":
                    performDeposit(bank, scanner);
                    break;
                case "3":
                    performWithdrawal(bank, scanner);
                    break;
                case "4":
                    checkBalance(bank, scanner);
                    break;
                case "5":
                    addInterest(bank, scanner);
                    break;
                case "6":
                    bank.displayAllAccounts();
                    break;
                case "7":
                    System.out.println("Thank you for using the Banking System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (!choice.equals("7"));

        scanner.close();
    }

    // Helper methods for cleaner main method
    private static void createAccount(Bank bank, Scanner scanner) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Initial Balance: ");
        double initialBal = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Is this a Savings Account? (y/n): ");
        String isSavings = scanner.nextLine().trim().toLowerCase();

        if (isSavings.equals("y")) {
            System.out.print("Enter Interest Rate (%): ");
            double rate = scanner.nextDouble();
            scanner.nextLine();
            SavingsAccount savings = new SavingsAccount(accNum, name, initialBal, rate);
            bank.addAccount(savings);
        } else {
            BankAccount regular = new BankAccount(accNum, name, initialBal);
            bank.addAccount(regular);
        }
    }

    private static void performDeposit(Bank bank, Scanner scanner) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = bank.findAccount(accNum);
        if (account != null) {
            System.out.print("Enter amount to deposit: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            account.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void performWithdrawal(Bank bank, Scanner scanner) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = bank.findAccount(accNum);
        if (account != null) {
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            account.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void checkBalance(Bank bank, Scanner scanner) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = bank.findAccount(accNum);
        if (account != null) {
            account.displayAccountInfo();
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void addInterest(Bank bank, Scanner scanner) {
        System.out.print("Enter Savings Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = bank.findAccount(accNum);
        if (account instanceof SavingsAccount) {
            ((SavingsAccount) account).addInterest();
        } else {
            System.out.println("Not a Savings Account or Account not found!");
        }
    }
}
