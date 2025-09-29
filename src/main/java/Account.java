import java.util.ArrayList;
import java.util.Scanner;

class Account {
  private String accountHolder;
  private double balance;
  private ArrayList<String> transactionHistory;

  public Account(String accountHolder, double initialBalance) {
    this.accountHolder = accountHolder;
    this.balance = initialBalance;
    this.transactionHistory = new ArrayList<>();
    transactionHistory.add("Account created with balance: " + initialBalance);
  }

  public void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
      transactionHistory.add("Deposited: " + amount + " | New Balance: " + balance);
      System.out.println("Successfully deposited ₹" + amount);
    } else {
      System.out.println("Deposit amount must be positive!");
    }
  }

  public void withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
      balance -= amount;
      transactionHistory.add("Withdrew: " + amount + " | New Balance: " + balance);
      System.out.println("Successfully withdrew ₹" + amount);
    } else {
      System.out.println("Insufficient balance or invalid amount!");
    }
  }

  public double getBalance() {
    return balance;
  }

  public void printTransactionHistory() {
    System.out.println("\nTransaction History for " + accountHolder + ":");
    for (String record : transactionHistory) {
      System.out.println(record);
    }
  }
}

