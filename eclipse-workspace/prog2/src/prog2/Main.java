package prog2;

import java.util.Scanner;

class BankAccount {
    String accName;
    String accType;
    double balance;
    static int totalAccs;

    // Default constructor
    public BankAccount() {
        System.out.println("The Bank Account Details are:");
    }

    // Constructor 1: Only account name
    public BankAccount(String accName) {
        this.accName = accName;
        this.accType = "Savings"; // Default account type
        this.balance = 0;
        totalAccs++;
    }

    // Constructor 2: Account name and initial deposit
    public BankAccount(String accName, double initDeposit) {
        this.accName = accName;
        this.accType = "Savings"; // Default account type
        this.balance = initDeposit;
        totalAccs++;
    }

    // Constructor 3: Account name, initial deposit, and account type
    public BankAccount(String accName, double initDeposit, String accType) {
        this.accName = accName;
        this.accType = accType;
        this.balance = initDeposit;
        totalAccs++;
    }

    // Overloaded deposit method: Deposit by amount only
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("The amount deposited: " + amount + ". The new balance is: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Overloaded deposit method: Deposit with transaction type (Cash or Cheque)
    public void deposit(double amount, String transactionType, Scanner scanner) {
        if (amount > 0) {
            if (transactionType.equalsIgnoreCase("Cheque")) {
                System.out.println("Enter cheque number:");
                String chequeNumber = scanner.nextLine();
                System.out.println("Enter cheque date (DD/MM/YYYY):");
                String chequeDate = scanner.nextLine();
                balance += amount;
                System.out.println("The amount deposited: " + amount + " via cheque (No: " + chequeNumber + ", Date: " + chequeDate + "). The new balance is: " + balance);
            } else if (transactionType.equalsIgnoreCase("Cash")) {
                balance += amount;
                System.out.println("The amount deposited: " + amount + " via cash. The new balance is: " + balance);
            } else {
                System.out.println("Invalid transaction type.");
            }
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to display account details
    public void displayAccountDetails() {
        System.out.println("Account Name: " + accName);
        System.out.println("Account Type: " + accType);
        System.out.println("Balance: " + balance);
    }

    // Static method to display total accounts
    public static void displayTotalAccounts() {
        System.out.println("Total accounts created: " + totalAccs);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Creating an account
        System.out.println("Enter account name:");
        String name = scanner.nextLine();

        System.out.println("Enter initial deposit (or 0 if none):");
        double deposit = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        System.out.println("Enter account type (or press Enter for default 'Savings'):");
        String type = scanner.nextLine();

        BankAccount account;
        if (type.isEmpty()) {
            if (deposit > 0) {
                account = new BankAccount(name, deposit);
            } else {
                account = new BankAccount(name);
            }
        } else {
            account = new BankAccount(name, deposit, type);
        }

        // Performing a deposit
        System.out.println("\nEnter deposit amount:");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        System.out.println("Enter transaction type (Cash or Cheque):");
        String transactionType = scanner.nextLine();

        account.deposit(amount, transactionType, scanner);

        // Display account details
        System.out.println("\n--- Account Details ---");
        account.displayAccountDetails();

        // Display total accounts
        BankAccount.displayTotalAccounts();

        scanner.close();
    }
}