import java.util.Scanner;

// 4. Class to represent the user's bank account
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }

    public double getBalance() {
        return balance;
    }

    // Deposit amount
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw amount (assumes validation already done)
    public void withdraw(double amount) {
        balance -= amount;
    }
}


// 1. Class to represent the ATM machine
class ATM {

    private BankAccount account;

    // 5. Connect ATM with BankAccount
    public ATM(BankAccount account) {
        this.account = account;
    }

    // Withdraw with validation
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient balance. Transaction failed.");
        } else {
            account.withdraw(amount);
            System.out.println("Withdrawal successful. Please collect your cash.");
            System.out.println("Updated Balance: " + account.getBalance());
        }
    }

    // Deposit with validation
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else {
            account.deposit(amount);
            System.out.println("Deposit successful.");
            System.out.println("Updated Balance: " + account.getBalance());
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Current Balance: " + account.getBalance());
    }
}

// 2. ATM user interface (console menu)
public class ATM_INTERFACE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create a bank account with some initial balance
        BankAccount userAccount = new BankAccount(5000.0);

        // Connect ATM with user account
        ATM atm = new ATM(userAccount);

        int choice=01;
        do {
            // 2. Design the user interface (menu)
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Validate that input is an integer
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number (1-4).");
                scanner.next(); // clear invalid input
                continue;
            }

             choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                        scanner.next();
                        break;
                    }
                    double depositAmount = scanner.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount. Please enter a valid number.");
                        scanner.next();
                        break;
                    }
                    double withdrawAmount = scanner.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select between 1 and 4.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
