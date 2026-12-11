
import javax.swing.*;
import java.awt.*;

public class ATM_GUI extends JFrame {

    private BankAccount account;
    private JLabel balanceLabel;
    private JTextField amountField;

    public ATM_GUI() {

        account = new BankAccount();

        setTitle("ATM Interface");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 240, 255));

        JLabel title = new JLabel("ATM INTERFACE");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(110, 25, 250, 35);
        panel.add(title);

        balanceLabel = new JLabel(
            "Available Balance: Rs. " + account.getBalance()
        );
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        balanceLabel.setBounds(70, 90, 320, 30);
        panel.add(balanceLabel);

        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setBounds(70, 145, 120, 25);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(190, 145, 180, 30);
        panel.add(amountField);

        JButton depositButton = new JButton("Deposit");
        depositButton.setBounds(70, 210, 130, 40);
        depositButton.setBackground(new Color(50, 150, 100));
        depositButton.setForeground(Color.WHITE);
        panel.add(depositButton);

        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(220, 210, 130, 40);
        withdrawButton.setBackground(new Color(200, 70, 70));
        withdrawButton.setForeground(Color.WHITE);
        panel.add(withdrawButton);

        JButton balanceButton = new JButton("Check Balance");
        balanceButton.setBounds(70, 275, 130, 40);
        panel.add(balanceButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(220, 275, 130, 40);
        panel.add(clearButton);

        depositButton.addActionListener(e -> depositMoney());
        withdrawButton.addActionListener(e -> withdrawMoney());
        balanceButton.addActionListener(e -> showBalance());

        clearButton.addActionListener(e -> amountField.setText(""));

        add(panel);
        setVisible(true);
    }

    private double getAmount() {

        try {

            double amount = Double.parseDouble(
                amountField.getText().trim()
            );

            if (!Double.isFinite(amount) || amount <= 0) {
                throw new NumberFormatException();
            }

            return amount;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid positive amount!"
            );

            return -1;
        }
    }

    private void depositMoney() {

        double amount = getAmount();

        if (amount > 0) {

            account.deposit(amount);
            updateBalance();

            JOptionPane.showMessageDialog(
                this,
                "Amount deposited successfully!"
            );

            amountField.setText("");
        }
    }

    private void withdrawMoney() {

        double amount = getAmount();

        if (amount > 0) {

            if (amount > account.getBalance()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Insufficient balance!"
                );

            } else {

                account.withdraw(amount);
                updateBalance();

                JOptionPane.showMessageDialog(
                    this,
                    "Withdrawal successful!"
                );
            }

            amountField.setText("");
        }
    }

    private void showBalance() {

        JOptionPane.showMessageDialog(
            this,
            "Available Balance: Rs. " + account.getBalance()
        );
    }

    private void updateBalance() {

        balanceLabel.setText(
            "Available Balance: Rs. " + account.getBalance()
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ATM_GUI());

    }
}
