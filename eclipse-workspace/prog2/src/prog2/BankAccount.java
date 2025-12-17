package prog2;

import java.util.Scanner;

import prg2.BankAccount;

class BankAccount {
    private String accountName;
    private String accountType;
    private double balance;
    private static int totalAccounts = 0; // Static variable to track the total accounts

    public BankAccount(String accountName) {
        this.accountName = accountName;
        this.accountType = "Savings";
        this.balance = 0;
        totalAccounts++;
    }

    public BankAccount(String accountName, double initialDeposit) {
        this.accountName = accountName;
        this.accountType = "Savings";
        this.balance = initialDeposit;
        totalAccounts++;
    }

    public BankAccount(String accountName, double initialDeposit, String accountType) {
        this.accountName = accountName;
        this.accountType = accountType;
        this.balance = initialDeposit;
        totalAccounts++;
    }
    
    public void deposit(double amount, String transactionType) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " via " + transactionType + ". New balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void deposit(double amount, String transactionType, String chequeNumber, String chequeDate) {
        if (amount > 0 && transactionType.equalsIgnoreCase("Cheque")) {
            balance += amount;
            System.out.println("Deposited " + amount + " via cheque (No: " + chequeNumber + ", Date: " + chequeDate + "). New balance: " + balance);
        } else {
            System.out.println("Invalid deposit or transaction type.");
        }
    }

    public static void displayTotalAccounts() {
        System.out.println("Total accounts created: " + totalAccounts);
    }

    public void displayAccountDetails() {
        System.out.println("Account Name: " + accountName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of accounts to create:");
        int numAccounts = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        BankAccount[] accounts = new BankAccount[numAccounts];

        for (int i = 0; i < numAccounts; i++) {
            System.out.println("\nCreating Account " + (i + 1) + ":");
            System.out.println("Enter account name:");
            String name = scanner.nextLine();

            System.out.println("Enter initial deposit (or 0 if none):");
            double deposit = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            System.out.println("Enter account type (or press Enter for default 'Savings'):");
            String type = scanner.nextLine();

            if (type.isEmpty()) {
                if (deposit > 0) {
                    accounts[i] = new BankAccount(name, deposit);
                } else {
                    accounts[i] = new BankAccount(name);
                }
            } else {
                accounts[i] = new BankAccount(name, deposit, type);
            }
        }

        for (int i = 0; i < numAccounts; i++) {
            System.out.println("\nTransaction for Account " + (i + 1) + ":");
            System.out.println("Enter deposit amount:");
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            System.out.println("Enter transaction type (Cash or Cheque):");
            String transactionType = scanner.nextLine();

            if (transactionType.equalsIgnoreCase("Cash")) {
                accounts[i].deposit(amount, transactionType);
            } else if (transactionType.equalsIgnoreCase("Cheque")) {
                System.out.println("Enter cheque number:");
                String chequeNumber = scanner.nextLine();
                System.out.println("Enter cheque date (DD/MM/YYYY):");
                String chequeDate = scanner.nextLine();

                accounts[i].deposit(amount, transactionType, chequeNumber, chequeDate);
            } else {
                System.out.println("Invalid transaction type. No deposit made.");
            }
        }

        System.out.println("\n--- Account Details ---");
        for (BankAccount account : accounts) {
            account.displayAccountDetails();
            System.out.println();
        }

        BankAccount.displayTotalAccounts();

        scanner.close();
    }
}
