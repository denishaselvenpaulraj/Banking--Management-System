
abstract class Account {

    private double balance;

    Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    abstract void calculateInterest();

    class SavingsAccount extends Account {

        SavingsAccount(double balance) {
            super(balance);
        }

        @Override
        void calculateInterest() {
            double interest = getBalance() * 0.05;
            System.out.println("Interest: " + interest);
        }
    }

    public class Main {

        public static void main(String[] args) {

            SavingsAccount account = new SavingsAccount(10000);

            System.out.println("Bank Account Details");

            System.out.println("Initial Balance: " + account.getBalance());

            account.deposit(2000);

            System.out.println("Updated Balance: " + account.getBalance());

            account.calculateInterest();
        }

    }
