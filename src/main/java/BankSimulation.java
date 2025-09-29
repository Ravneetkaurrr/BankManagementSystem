import java.util.Scanner;

public class BankSimulation {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // Create an account
    System.out.print("Enter account holder name: ");
    String name = sc.nextLine();
    System.out.print("Enter initial deposit: ");
    double initialBalance = sc.nextDouble();
    Account account = new Account(name, initialBalance);

    int choice;
    do {
      System.out.println("\n--- Bank Menu ---");
      System.out.println("1. Deposit");
      System.out.println("2. Withdraw");
      System.out.println("3. Check Balance");
      System.out.println("4. Transaction History");
      System.out.println("5. Exit");
      System.out.print("Enter your choice: ");
      choice = sc.nextInt();

      switch (choice) {
        case 1:
          System.out.print("Enter deposit amount: ");
          double depositAmount = sc.nextDouble();
          account.deposit(depositAmount);
          break;
        case 2:
          System.out.print("Enter withdrawal amount: ");
          double withdrawAmount = sc.nextDouble();
          account.withdraw(withdrawAmount);
          break;
        case 3:
          System.out.println("Current Balance: ₹" + account.getBalance());
          break;
        case 4:
          account.printTransactionHistory();
          break;
        case 5:
          System.out.println("Exiting... Thank you!");
          break;
        default:
          System.out.println("Invalid choice! Try again.");
      }
    } while (choice != 5);

    sc.close();
  }
}


