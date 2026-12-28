package oopsConcepts;

class BankAccount {

    int accountNumber;
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();

        b1.accountNumber = 101;
        b1.accountHolder = "Arun";
        b1.balance = 5000;

        b1.deposit(2000);
        b1.withdraw(1000);

        b1.displayBalance();
    }
}