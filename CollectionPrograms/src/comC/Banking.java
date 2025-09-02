package comC;

import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    int accountId;
    String accountHolder;
    double balance;
    ArrayList<String> transactions;

    BankAccount(int accountId, String accountHolder, double balance) {
        this.accountId = accountId;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<String>();
        transactions.add("Account created with balance: " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount + ", New Balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
            transactions.add("Failed withdrawal attempt: " + amount);
        } else {
            balance -= amount;
            transactions.add("Withdrawn: " + amount + ", New Balance: " + balance);
        }
    }

    void showTransactions() {
        System.out.println("--- Transaction History for " + accountHolder + " ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

    @Override
    public String toString() {
        return "AccountID: " + accountId + ", Holder: " + accountHolder + ", Balance: " + balance;
    }
}

public class Banking {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();

        while (true) {
            System.out.println("\n==== BANKING SYSTEM ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Transaction History");
            System.out.println("5. Display Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Account ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Account Holder Name: ");
                String name = sc.next();
                System.out.print("Enter Initial Balance: ");
                double balance = sc.nextDouble();

                accounts.add(new BankAccount(id, name, balance));
                System.out.println("✅ Account created successfully!");
            } 
            else if (choice == 2) { // Deposit
                System.out.print("Enter Account ID: ");
                int id = sc.nextInt();
                BankAccount acc = null;
                for (BankAccount a : accounts) {
                    if (a.accountId == id) {
                        acc = a;
                        break;
                    }
                }
                if (acc != null) {
                    System.out.print("Enter amount to deposit: ");
                    double amt = sc.nextDouble();
                    acc.deposit(amt);
                    System.out.println("✅ Deposit successful!");
                } else {
                    System.out.println("❌ Account not found!");
                }
            } 
            else if (choice == 3) { // Withdraw
                System.out.print("Enter Account ID: ");
                int id = sc.nextInt();
                BankAccount acc = null;
                for (BankAccount a : accounts) {
                    if (a.accountId == id) {
                        acc = a;
                        break;
                    }
                }
                if (acc != null) {
                    System.out.print("Enter amount to withdraw: ");
                    double amt = sc.nextDouble();
                    acc.withdraw(amt);
                } else {
                    System.out.println("❌ Account not found!");
                }
            } 
            else if (choice == 4) { // Transaction history
                System.out.print("Enter Account ID: ");
                int id = sc.nextInt();
                BankAccount acc = null;
                for (BankAccount a : accounts) {
                    if (a.accountId == id) {
                        acc = a;
                        break;
                    }
                }
                if (acc != null) {
                    acc.showTransactions();
                } else {
                    System.out.println("❌ Account not found!");
                }
            } 
            else if (choice == 5) { // Display all accounts
                System.out.println("--- All Accounts ---");
                for (BankAccount a : accounts) {
                    System.out.println(a);
                }
            } 
            else if (choice == 6) {
                System.out.println("👋 Exiting Banking System...");
                break;
            } 
            else {
                System.out.println("⚠️ Invalid choice! Please try again.");
            }
        }
    }
}
