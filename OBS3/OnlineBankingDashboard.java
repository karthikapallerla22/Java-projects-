import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;

public class OnlineBankingDashboard extends JFrame implements ActionListener {

    // ================= COMPONENTS =================

    JLabel titleLabel;
    JLabel welcomeLabel;
    JLabel balanceLabel;
    JLabel statusLabel;

    JTextField nameField;
    JTextField amountField;
    JTextField transferField;
    JTextField accountField;

    JPasswordField passwordField;

    JButton createButton;
    JButton loginButton;
    JButton depositButton;
    JButton withdrawButton;
    JButton transferButton;
    JButton logoutButton;
    JButton resetButton;

    JTable transactionTable;
    DefaultTableModel tableModel;

    JPanel leftPanel;
    JPanel rightPanel;
    JPanel topPanel;
    JPanel centerPanel;
    JPanel bottomPanel;

    // ================= DATA =================

    double balance = 0.0;
    boolean loggedIn = false;

    String savedUser = "";
    String savedPassword = "";
    String accountNumber = "";

    ArrayList<String> transactions = new ArrayList<>();

    Font titleFont = new Font("Arial", Font.BOLD, 28);
    Font labelFont = new Font("Arial", Font.BOLD, 16);
    Font buttonFont = new Font("Arial", Font.BOLD, 14);

    // ================= CONSTRUCTOR =================

    OnlineBankingDashboard() {

        setTitle("ONLINE BANKING SYSTEM");
        setSize(1250, 750);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= TOP PANEL =================

        topPanel = new JPanel();
        topPanel.setBackground(new Color(10, 45, 90));
        topPanel.setPreferredSize(new Dimension(1200, 80));

        titleLabel = new JLabel("ONLINE BANKING SYSTEM DASHBOARD");
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.WHITE);

        topPanel.add(titleLabel);

        // ================= LEFT PANEL =================

        leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBackground(new Color(240, 248, 255));
        leftPanel.setPreferredSize(new Dimension(380, 600));

        Border border = BorderFactory.createLineBorder(Color.GRAY, 2);
        leftPanel.setBorder(border);

        JLabel userLabel = new JLabel("Customer Name:");
        userLabel.setBounds(30, 40, 180, 30);
        userLabel.setFont(labelFont);

        nameField = new JTextField();
        nameField.setBounds(30, 75, 300, 35);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 130, 180, 30);
        passLabel.setFont(labelFont);

        passwordField = new JPasswordField();
        passwordField.setBounds(30, 165, 300, 35);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 220, 180, 30);
        amountLabel.setFont(labelFont);

        amountField = new JTextField();
        amountField.setBounds(30, 255, 300, 35);

        JLabel transferLabel = new JLabel("Transfer Amount:");
        transferLabel.setBounds(30, 310, 180, 30);
        transferLabel.setFont(labelFont);

        transferField = new JTextField();
        transferField.setBounds(30, 345, 300, 35);

        JLabel accountLabel = new JLabel("Receiver Account No:");
        accountLabel.setBounds(30, 400, 250, 30);
        accountLabel.setFont(labelFont);

        accountField = new JTextField();
        accountField.setBounds(30, 435, 300, 35);

        // ================= BUTTONS =================

        createButton = new JButton("Create Account");
        createButton.setBounds(30, 500, 140, 40);
        createButton.setFont(buttonFont);
        createButton.setBackground(new Color(0, 153, 76));
        createButton.setForeground(Color.WHITE);

        loginButton = new JButton("Login");
        loginButton.setBounds(190, 500, 140, 40);
        loginButton.setFont(buttonFont);
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);

        depositButton = new JButton("Deposit");
        depositButton.setBounds(30, 560, 140, 40);
        depositButton.setFont(buttonFont);
        depositButton.setBackground(new Color(255, 153, 0));
        depositButton.setForeground(Color.WHITE);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(190, 560, 140, 40);
        withdrawButton.setFont(buttonFont);
        withdrawButton.setBackground(new Color(204, 0, 0));
        withdrawButton.setForeground(Color.WHITE);

        transferButton = new JButton("Transfer Funds");
        transferButton.setBounds(30, 620, 140, 40);
        transferButton.setFont(buttonFont);
        transferButton.setBackground(new Color(102, 0, 153));
        transferButton.setForeground(Color.WHITE);

        resetButton = new JButton("Reset");
        resetButton.setBounds(190, 620, 140, 40);
        resetButton.setFont(buttonFont);
        resetButton.setBackground(Color.GRAY);
        resetButton.setForeground(Color.WHITE);

        // ================= RIGHT PANEL =================

        rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);

        welcomeLabel = new JLabel("WELCOME TO ONLINE BANKING SYSTEM");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        welcomeLabel.setBorder(new EmptyBorder(20, 10, 20, 10));

        balanceLabel = new JLabel("Available Balance : ₹ 0.0");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        balanceLabel.setForeground(new Color(0, 102, 51));
        balanceLabel.setHorizontalAlignment(JLabel.CENTER);

        statusLabel = new JLabel("STATUS : NOT LOGGED IN");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setForeground(Color.RED);
        statusLabel.setHorizontalAlignment(JLabel.CENTER);

        // ================= TABLE =================

        String[] columns = {
                "Transaction ID",
                "Type",
                "Amount",
                "Date & Time"
        };

        tableModel = new DefaultTableModel(columns, 0);

        transactionTable = new JTable(tableModel);
        transactionTable.setRowHeight(30);
        transactionTable.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(transactionTable);

        // ================= CENTER PANEL =================

        centerPanel = new JPanel(new GridLayout(3, 1));

        centerPanel.add(welcomeLabel);
        centerPanel.add(balanceLabel);
        centerPanel.add(statusLabel);

        rightPanel.add(centerPanel, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        // ================= ADD COMPONENTS =================

        leftPanel.add(userLabel);
        leftPanel.add(nameField);

        leftPanel.add(passLabel);
        leftPanel.add(passwordField);

        leftPanel.add(amountLabel);
        leftPanel.add(amountField);

        leftPanel.add(transferLabel);
        leftPanel.add(transferField);

        leftPanel.add(accountLabel);
        leftPanel.add(accountField);

        leftPanel.add(createButton);
        leftPanel.add(loginButton);
        leftPanel.add(depositButton);
        leftPanel.add(withdrawButton);
        leftPanel.add(transferButton);
        leftPanel.add(resetButton);

        add(topPanel, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        // ================= ACTION LISTENERS =================

        createButton.addActionListener(this);
        loginButton.addActionListener(this);
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        transferButton.addActionListener(this);
        resetButton.addActionListener(this);

        setVisible(true);
    }

    // ================= TRANSACTION FUNCTION =================

    public void addTransaction(String type, double amount) {

        Random random = new Random();

        int transactionID = 100000 + random.nextInt(900000);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String time =
                LocalDateTime.now().format(formatter);

        tableModel.addRow(new Object[]{
                transactionID,
                type,
                "₹ " + amount,
                time
        });
    }

    // ================= ACTION EVENTS =================

    public void actionPerformed(ActionEvent e) {

        // ================= CREATE ACCOUNT =================

        if (e.getSource() == createButton) {

            String user = nameField.getText();
            String pass = String.valueOf(passwordField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please Enter Username & Password");

            } else {

                savedUser = user;
                savedPassword = pass;

                Random random = new Random();
                accountNumber = "ACC" + (100000 + random.nextInt(900000));

                JOptionPane.showMessageDialog(this,
                        "Account Created Successfully\n"
                                + "Account Number : " + accountNumber);

                welcomeLabel.setText("WELCOME " + savedUser);
            }
        }

        // ================= LOGIN =================

        if (e.getSource() == loginButton) {

            String user = nameField.getText();
            String pass = String.valueOf(passwordField.getPassword());

            if (user.equals(savedUser) &&
                    pass.equals(savedPassword)) {

                loggedIn = true;

                statusLabel.setText("STATUS : LOGGED IN");
                statusLabel.setForeground(new Color(0, 153, 0));

                JOptionPane.showMessageDialog(this,
                        "Login Successful");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password");

            }
        }

        // ================= DEPOSIT =================

        if (e.getSource() == depositButton) {

            if (!loggedIn) {

                JOptionPane.showMessageDialog(this,
                        "Please Login First");

                return;
            }

            try {

                double amount =
                        Double.parseDouble(amountField.getText());

                if (amount <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Invalid Deposit Amount");

                    return;
                }

                balance += amount;

                balanceLabel.setText(
                        "Available Balance : ₹ " + balance);

                addTransaction("Deposit", amount);

                JOptionPane.showMessageDialog(this,
                        "Amount Deposited Successfully");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid Amount");
            }
        }

        // ================= WITHDRAW =================

        if (e.getSource() == withdrawButton) {

            if (!loggedIn) {

                JOptionPane.showMessageDialog(this,
                        "Please Login First");

                return;
            }

            try {

                double amount =
                        Double.parseDouble(amountField.getText());

                if (amount > balance) {

                    JOptionPane.showMessageDialog(this,
                            "Insufficient Balance");

                    return;
                }

                if (amount <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Invalid Withdraw Amount");

                    return;
                }

                balance -= amount;

                balanceLabel.setText(
                        "Available Balance : ₹ " + balance);

                addTransaction("Withdraw", amount);

                JOptionPane.showMessageDialog(this,
                        "Amount Withdrawn Successfully");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid Amount");
            }
        }

        // ================= FUND TRANSFER =================

        if (e.getSource() == transferButton) {

            if (!loggedIn) {

                JOptionPane.showMessageDialog(this,
                        "Please Login First");

                return;
            }

            try {

                double amount =
                        Double.parseDouble(transferField.getText());

                String receiver =
                        accountField.getText();

                if (receiver.isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                            "Enter Receiver Account Number");

                    return;
                }

                if (amount > balance) {

                    JOptionPane.showMessageDialog(this,
                            "Insufficient Balance");

                    return;
                }

                if (amount <= 0) {

                    JOptionPane.showMessageDialog(this,
                            "Invalid Transfer Amount");

                    return;
                }

                balance -= amount;

                balanceLabel.setText(
                        "Available Balance : ₹ " + balance);

                addTransaction("Transfer", amount);

                JOptionPane.showMessageDialog(this,
                        "₹ " + amount
                                + " Transferred To "
                                + receiver);

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid Transfer Amount");
            }
        }

        // ================= RESET =================

        if (e.getSource() == resetButton) {

            nameField.setText("");
            passwordField.setText("");
            amountField.setText("");
            transferField.setText("");
            accountField.setText("");

        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new OnlineBankingDashboard();
        });
    }
}