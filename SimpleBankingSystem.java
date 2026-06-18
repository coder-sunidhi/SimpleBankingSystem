// Simple Banking System in Java - Demonstrating OOP Concepts
// Task 3: Build a simple banking system using Java

import java.util.ArrayList;
import java.util.Scanner;

// Base Class: Bank Account (Encapsulation)
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance > 0 ? initialBalance : 0;
    }

    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully. New balance: ₹" + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully. New balance: ₹" + balance);
            return true;
        } else {
            System.out.println("Insufficient balance or invalid amount!");
            return false;
        }
    }

    // Display account info
    public void displayAccountInfo() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₹" + balance);
        System.out.println("-----------------------");
    }
}

// Derived Class: Savings Account (Inheritance + Polymorphism)
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    // Method to add interest (Polymorphism example)
    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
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

// Bank Class: Manages multiple accounts (Composition)
class Bank {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {
        accounts.add(account);
        System.out.println("Account created successfully! Account Number: " + account.getAccountNumber());
    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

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

// Main Class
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
                    System.out.print("Enter Account Number: ");
                    String accNum = scanner.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double initialBal = scanner.nextDouble();
                    scanner.nextLine(); // consume newline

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
                    break;

                case "2":
                    System.out.print("Enter Account Number: ");
                    String depAcc = scanner.nextLine();
                    BankAccount depAccount = bank.findAccount(depAcc);
                    if (depAccount != null) {
                        System.out.print("Enter amount to deposit: ");
                        double depAmount = scanner.nextDouble();
                        scanner.nextLine();
                        depAccount.deposit(depAmount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case "3":
                    System.out.print("Enter Account Number: ");
                    String withAcc = scanner.nextLine();
                    BankAccount withAccount = bank.findAccount(withAcc);
                    if (withAccount != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double withAmount = scanner.nextDouble();
                        scanner.nextLine();
                        withAccount.withdraw(withAmount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case "4":
                    System.out.print("Enter Account Number: ");
                    String balAcc = scanner.nextLine();
                    BankAccount balanceAccount = bank.findAccount(balAcc);
                    if (balanceAccount != null) {
                        balanceAccount.displayAccountInfo();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case "5":
                    System.out.print("Enter Savings Account Number: ");
                    String intAcc = scanner.nextLine();
                    BankAccount interestAccount = bank.findAccount(intAcc);
                    if (interestAccount instanceof SavingsAccount) {
                        ((SavingsAccount) interestAccount).addInterest();
                    } else {
                        System.out.println("Not a Savings Account or Account not found!");
                    }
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
}
