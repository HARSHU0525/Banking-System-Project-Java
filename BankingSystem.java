import java.util.*;

// Base class
class Account {
    private int accNumber;
    private String name;
    private double balance;

    public Account(int accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    // Getters
    public int getAccNumber() {
        return accNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Setter for balance (controlled access)
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void display() {
        System.out.println("Account No: " + accNumber + ", Name: " + name + ", Balance: " + balance);
    }
}

// Derived class
class SavingsAccount extends Account {

    public SavingsAccount(int accNumber, String name, double balance) {
        super(accNumber, name, balance);
    }

    // Method overriding using getter/setter
    public void withdraw(double amount) {
        if (amount > getBalance()) {
            System.out.println("Insufficient Balance!");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: " + amount);
        }
    }
}

// Main class
public class BankingSystem {

    static ArrayList<SavingsAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Accounts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        displayAccounts();
                        break;
                    case 5:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input!");
                sc.nextLine();
            }

        } while (choice != 5);
    }

    public static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        accounts.add(new SavingsAccount(accNo, name, balance));
        System.out.println("Account Created!");
    }

    public static void deposit() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (SavingsAccount acc : accounts) {
            if (acc.getAccNumber() == accNo) {
                System.out.print("Enter Amount: ");
                double amount = sc.nextDouble();
                acc.deposit(amount);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    public static void withdraw() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        for (SavingsAccount acc : accounts) {
            if (acc.getAccNumber() == accNo) {
                System.out.print("Enter Amount: ");
                double amount = sc.nextDouble();
                acc.withdraw(amount);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    public static void displayAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return;
        }

        for (SavingsAccount acc : accounts) {
            acc.display();
        }
    }
}
