class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    public void printDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String holderName, double balance, double interestRate) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > getBalance()) {
            System.out.println("Withdrawal denied! Not enough balance.");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn from Savings: " + amount);
        }
    }

    public void applyInterest() {
        double interest = getBalance() * (interestRate / 100);
        setBalance(getBalance() + interest);
        System.out.println("Interest Applied: " + interest);
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("101", "Raghav", 5000);
        acc1.deposit(2000);
        acc1.withdraw(1500);
        System.out.println("\nFinal Details of BankAccount:");
        acc1.printDetails();

        SavingsAccount sav1 = new SavingsAccount("202", "Aman", 8000, 5.0);
        sav1.deposit(3000);
        sav1.withdraw(12000);
        sav1.withdraw(2000);
        sav1.applyInterest();

        System.out.println("\nFinal Details of SavingsAccount:");
        sav1.printDetails();
    }
}
