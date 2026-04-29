import javax.swing.*;
import java.awt.*;

public class BankGUI {

    private BankService service = new BankService();

    private JFrame frame;
    private JTextArea output;

    private JTextField accNoField;
    private JTextField nameField;
    private JTextField amountField;

    public BankGUI() {
        initUI();
    }

    private void initUI() {

        frame = new JFrame("Bank App");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ===== INPUT PANEL =====
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        accNoField = new JTextField();
        nameField = new JTextField();
        amountField = new JTextField();

        inputPanel.add(new JLabel("Account Number:"));
        inputPanel.add(accNoField);

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);

        frame.add(inputPanel, BorderLayout.NORTH);

        // ===== BUTTONS =====
        JPanel btnPanel = new JPanel(new GridLayout(2, 3, 5, 5));

        JButton createBtn = new JButton("Create");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton transferBtn = new JButton("Transfer");
        JButton historyBtn = new JButton("History");
        JButton balanceBtn = new JButton("Balance");

        btnPanel.add(createBtn);
        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);
        btnPanel.add(transferBtn);
        btnPanel.add(historyBtn);
        btnPanel.add(balanceBtn);

        frame.add(btnPanel, BorderLayout.CENTER);

        // ===== OUTPUT =====
        output = new JTextArea();
        output.setEditable(false);
        frame.add(new JScrollPane(output), BorderLayout.SOUTH);

        // ======================
        // ACTIONS (SAFE)
        // ======================

        createBtn.addActionListener(e -> {
            try {
                int acc = getInt(accNoField, "Account Number");
                String name = nameField.getText().trim();

                if (name.isEmpty()) {
                    showError("Name is required");
                    return;
                }

                service.createAccount(acc, name);
                output.append("Account created: " + acc + "\n");

            } catch (Exception ignored) {}
        });

        depositBtn.addActionListener(e -> {
            try {
                int acc = getInt(accNoField, "Account Number");
                double amt = getDouble(amountField, "Amount");

                service.deposit(acc, amt);
                output.append("Deposited " + amt + "\n");

            } catch (Exception ignored) {}
        });

        withdrawBtn.addActionListener(e -> {
            try {
                int acc = getInt(accNoField, "Account Number");
                double amt = getDouble(amountField, "Amount");

                service.withdraw(acc, amt);
                output.append("Withdraw attempt: " + amt + "\n");

            } catch (Exception ignored) {}
        });

        transferBtn.addActionListener(e -> {
            try {
                int from = getInt(accNoField, "From Account");
                double amt = getDouble(amountField, "Amount");

                String toStr = JOptionPane.showInputDialog("Enter TO account:");
                if (toStr == null || toStr.trim().isEmpty()) {
                    showError("Destination account required");
                    return;
                }

                int to = Integer.parseInt(toStr.trim());

                service.transfer(from, to, amt);
                output.append("Transferred " + amt + " from " + from + " to " + to + "\n");

            } catch (Exception ignored) {}
        });

        historyBtn.addActionListener(e -> {
            try {
                int acc = getInt(accNoField, "Account Number");

                output.append("\n--- HISTORY ---\n");
                service.showHistory(acc);

            } catch (Exception ignored) {}
        });

        balanceBtn.addActionListener(e -> {
            try {
                int acc = getInt(accNoField, "Account Number");

                service.checkBalance(acc);

            } catch (Exception ignored) {}
        });

        frame.setVisible(true);
    }

    // ======================
    // SAFE HELPERS
    // ======================

    private int getInt(JTextField field, String name) {
        String value = field.getText().trim();

        if (value.isEmpty()) {
            showError(name + " is required");
            throw new IllegalArgumentException();
        }

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            showError(name + " must be a number");
            throw e;
        }
    }

    private double getDouble(JTextField field, String name) {
        String value = field.getText().trim();

        if (value.isEmpty()) {
            showError(name + " is required");
            throw new IllegalArgumentException();
        }

        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            showError(name + " must be a number");
            throw e;
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(frame, msg);
    }

    public static void main(String[] args) {
        new BankGUI();
    }
}
