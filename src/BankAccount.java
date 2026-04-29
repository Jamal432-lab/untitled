import java.util.ArrayList;

public class BankAccount {

    private int accountNumber;
    private String owner;
    private double balance;
    private ArrayList<String> history;

    public BankAccount(int accountNumber, String owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0;
        this.history = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited: " + amount);
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            return true;
        }
        return false;
    }//

    public void addHistory(String record) {
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet");
        } else {
            for (String h : history) {
                System.out.println(h);
            }
        }
    }
}
