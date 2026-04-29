import java.util.ArrayList;

public class BankService {

    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void createAccount(int accNo, String owner) {
        accounts.add(new BankAccount(accNo, owner));
        System.out.println("Account created successfully");
    }

    public BankAccount findAccount(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    public void deposit(int accNo, double amount, boolean msg) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            acc.deposit(amount);
            // remove or keep silent for GUI use
        } else {
            System.out.println("Account not found");
        }
    }

    public void withdraw(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null && acc.withdraw(amount)) {
            System.out.println("Withdraw successful");
        } else {
            System.out.println("Failed transaction");
        }
    }

    public void checkBalance(int accNo) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            System.out.println("Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found");
        }
    }

    // 🔥 NEW: TRANSFER
    public void transfer(int fromAcc, int toAcc, double amount) {

        BankAccount sender = findAccount(fromAcc);
        BankAccount receiver = findAccount(toAcc);

        if (sender == null || receiver == null) {
            System.out.println("Invalid account");
            return;
        }

        if (sender.withdraw(amount)) {
            receiver.deposit(amount);

            sender.addHistory("Sent " + amount + " to " + toAcc);
            receiver.addHistory("Received " + amount + " from " + fromAcc);

            System.out.println("Transfer successful");
        } else {
            System.out.println("Transfer failed");
        }
    }

    // 🔥 NEW: HISTORY
    public void showHistory(int accNo) {
        BankAccount acc = findAccount(accNo);

        if (acc != null) {
            acc.showHistory();
        } else {
            System.out.println("Account not found");
        }
    }

    public void deposit(int acc, double amt) {
        
    }
}
