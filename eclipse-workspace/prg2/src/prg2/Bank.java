package prg2;

import java.util.*;
class BankAccount {
	String accname;
	String acctype;
	double balance;
	static int totalaccs;
	public BankAccount() {
		System.out.println("The Bank Account Details are:");
		}
	public BankAccount(String accname) {
		this.accname=accname;
		this.acctype="Savings";
		this.balance=0;
		totalaccs++;
	}
	public BankAccount(String accname,Double iniDeposit) {
		this.accname=accname;
		this.acctype="Savings";
		this.balance=iniDeposit;
		totalaccs++;
	}
	public BankAccount(String accname,double iniDeposit,String acctype) {
		this.accname=accname;
		this.acctype=acctype;
		this.balance=iniDeposit;
		totalaccs++;
	}
	public void deposit(double amount) {
		if(amount>0)
		{
			balance +=amount;
			System.out.println("The amount deposited"+amount+". The new balance is"+balance);
		}
		else {
			System.out.println("Invalid deposit amount.");
			}
	}
	public void deposit(double amount,String transactionType) {
		if(amount>0) {
			balance +=amount;
			System.out.println("The amount deposited"+amount+"through"+transactionType+". The new balance is"+balance);
		}
	}
	public void deposit(double amount,String transactionType,String chequeno, String chequedate) {
		if(amount>0 && transactionType.equalsIgnoreCase("Cheque")) {
			balance +=amount;
			System.out.println("The amount deposited"+amount+"through cheque with cheque number:"+chequeno+"and Date:"+chequedate+". The new balance is"+balance);
		}
		else {
			System.out.println("Invalid transaction type");
		}
	}
	public static void displaytotalaccs() {
		System.out.println("The total counts of the accounts created:"+totalaccs);
	}
	public void displayaccountdetails() {
		System.out.println("Account holder name:"+accname);
		System.out.println("AccountType :"+acctype);
		System.out.println("Balance amount:"+balance);
	}
}
public class Bank {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of accounts to be created:");
		int accounts=sc.nextInt();
		sc.nextLine();
		BankAccount[] acc=new BankAccount[accounts];
		for(int i=0; i<accounts;i++) {
			System.out.println("Creating account"+(i+1)+":");
			System.out.println("Enter Account holder name:");
			String name=sc.nextLine();
			System.out.println("Enter initial deposit. Enter 0 if there is no initial deposit:");
			double deposit=sc.nextDouble();
			sc.nextLine();
			System.out.println("Enter account type as Savings or Current:");
			String type=sc.nextLine();
			if(type.isEmpty()) {
				if(deposit>0) {
					acc[i]=new BankAccount(name,deposit);
				}
				else {
					acc[i]=new BankAccount(name);
				}
			}
			else {
				acc[i]=new BankAccount(name,deposit,type);
			}
			}
		for(int i=0;i<accounts;i++) {
			System.out.println("Transaction for account"+(i+1)+":");
			System.out.println("Enter the amount to be deposited:");
			double amount=sc.nextDouble();
			sc.nextLine();
			System.out.println("Enter the type of transaction as either cash or cheque:");
			String transactionType=sc.nextLine();
			if(transactionType.equalsIgnoreCase("Cash")) {
				acc[i].deposit(amount,transactionType);
			}
			else if (transactionType.equalsIgnoreCase("Cheque")) {
				System.out.println("Enter cheque number:");
				String chequeno=sc.nextLine();
				System.out.println("Enter cheque date in DD/MM/YYYY format:");
				String chequedate=sc.nextLine();acc[i].deposit(amount,transactionType,chequeno,chequedate);
			}
			else {
				System.out.println("Invalid transaction type. No deposit made.");
			}
		}
		System.out.println("\n\n---------Account Details---------");
		for(BankAccount account: acc) {
			account.displayaccountdetails();
			System.out.println();
		}
		BankAccount.displaytotalaccs();
	}
}