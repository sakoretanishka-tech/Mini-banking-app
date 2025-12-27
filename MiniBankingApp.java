import java.io.*;
import java.util.*;

class Account {
    private double balance;
    private final String fileName = "account_balance.txt";

    // Constructor: Load balance from file if it exists
    public Account() {
        try {
            File file = new File(fileName);
            if (file.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(file));
                balance = Double.parseDouble(br.readLine());
                br.close();
            } else {
                balance = 0.0;
                saveBalance(); // create file with initial balance
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading balance. Setting to 0.");
            balance = 0.0;
        }
    }

    // Method to deposit money
    public void deposit(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Deposit amount must be greater than zero!");
        }
        balance += amount;
        saveBalance();
        System.out.println("Deposited Rs." + amount + ". New Balance: Rs." + balance);
    }

    // Method to withdraw money
    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Withdrawal amount must be greater than zero!");
        }
        if (amount > balance) {
            throw new Exception("Insufficient Balance!");
        }
        balance -= amount;
        saveBalance();
        System.out.println("Withdrawn Rs." + amount + ". Remaining Balance: Rs." + balance);
    }

    // Method to check balance
    public void checkBalance() {
        System.out.println("Current Balance: Rs." + balance);
    }

    // Save current balance to file
    private void saveBalance() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write(String.valueOf(balance));
        } catch (IOException e) {
            System.out.println("Error saving balance to file!");
        }
    }
}

public class MiniBankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account();
        int choice = 0;

        System.out.println("Welcome to Mini Banking Application\n");

        while (true) {
            try {
                System.out.println("\nSelect an option:");
                System.out.println("1 Deposit");
                System.out.println("2 Withdraw");
                System.out.println("3 Check Balance");
                System.out.println("4 Exit");
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: Rs.");
                        double dep = Double.parseDouble(sc.nextLine());
                        acc.deposit(dep);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: Rs.");
                        double wd = Double.parseDouble(sc.nextLine());
                        acc.withdraw(wd);
                        break;

                    case 3:
                        acc.checkBalance();
                        break;

                    case 4:
                        System.out.println("Thank you for banking with us!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Please select 1-4.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            } catch (Exception e) {
                System.out.println("Warning" + e.getMessage());
            }
        }
    }
}
