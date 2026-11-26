import java.util.Scanner;

class InvalidMenuOptionException extends Exception {
    public InvalidMenuOptionException(String message) {
        super(message);
    }
}

class InsufficientOpeningBalanceException extends Exception {
    public InsufficientOpeningBalanceException(String message) {
        super(message);
    }
}

class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private String accountHolder;
    private double balance;
    public static final double MIN_OPENING_BALANCE = 500.0;

    public BankAccount(String accountHolder, double openingBalance) throws InsufficientOpeningBalanceException {
        if (openingBalance < MIN_OPENING_BALANCE) {
            throw new InsufficientOpeningBalanceException(
                "Opening balance must be at least " + MIN_OPENING_BALANCE + ". Received: " + openingBalance
            );
        }
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than 0.");
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than 0.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds! Requested: " + amount + ", Available Balance: " + balance
            );
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolder + " | Current Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = null;

        System.out.println("=== Welcome to Codingal Banking Services (CBS) ===");

        while (account == null) {
            try {
                System.out.print("Enter account holder name: ");
                String name = scanner.nextLine().trim();

                System.out.print("Enter opening balance (min " + BankAccount.MIN_OPENING_BALANCE + "): ");
                double openingBalance = Double.parseDouble(scanner.nextLine().trim());

                account = new BankAccount(name, openingBalance);
                System.out.println("Account created successfully!");
            } catch (InsufficientOpeningBalanceException e) {
                System.out.println("Exception: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Exception: Please enter a valid numeric amount.");
            }
        }

        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice < 1 || choice > 4) {
                    throw new InvalidMenuOptionException("Menu option " + choice + " is not available. Select 1 to 4.");
                }

                switch (choice) {
                    case 1:
                        account.checkBalance();
                        break;
                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double depAmount = Double.parseDouble(scanner.nextLine().trim());
                        account.deposit(depAmount);
                        break;
                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withAmount = Double.parseDouble(scanner.nextLine().trim());
                        account.withdraw(withAmount);
                        break;
                    case 4:
                        running = false;
                        System.out.println("Thank you for using Codingal Banking Services!");
                        break;
                }
            } catch (InvalidMenuOptionException | InvalidAmountException | InsufficientFundsException e) {
                System.out.println("Exception caught: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Exception caught: Invalid number format entered.");
            } finally {
                System.out.println("[Transaction check completed]");
            }
        }

        scanner.close();
    }
}
