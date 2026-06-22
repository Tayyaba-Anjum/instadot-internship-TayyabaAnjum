package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class BankingManagementSystem {

    public static void openDashboard() {

        JFrame frame =
                new JFrame(
                        "Banking Management System"
                );

        ArrayList<Customer> customers =
                new ArrayList<>();

        ArrayList<Account> accounts =
                new ArrayList<>();

        ArrayList<Transaction> transactions =
                new ArrayList<>();

        int[] transactionCounter = {1};

        frame.setSize(1100, 750);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        JTabbedPane tabbedPane =
                new JTabbedPane();

        JPanel customerPanel =
                new JPanel();

        customerPanel.setLayout(null);

        // Customer Form

        JLabel customerIdLabel =
                new JLabel("Customer ID:");

        customerIdLabel.setBounds(30, 30, 100, 25);

        JTextField customerIdField =
                new JTextField();

        customerIdField.setBounds(150, 30, 150, 25);

        JLabel customerNameLabel =
                new JLabel("Customer Name:");

        customerNameLabel.setBounds(30, 70, 120, 25);

        JTextField customerNameField =
                new JTextField();

        customerNameField.setBounds(150, 70, 150, 25);

// Buttons

        JButton createCustomerButton =
                new JButton("Create Customer");

        createCustomerButton.setBounds(
                30,
                130,
                150,
                30
        );

        JButton deleteCustomerButton =
                new JButton("Delete");

        deleteCustomerButton.setBounds(
                190,
                130,
                100,
                30
        );

// Search

        JTextField customerSearchField =
                new JTextField();

        customerSearchField.setBounds(
                350,
                130,
                150,
                30
        );

        JButton customerSearchButton =
                new JButton("Search");

        customerSearchButton.setBounds(
                520,
                130,
                100,
                30
        );

// Table

        String[] customerColumns = {
                "Customer ID",
                "Customer Name"
        };

        DefaultTableModel customerModel =
                new DefaultTableModel(
                        customerColumns,
                        0
                );

        JTable customerTable =
                new JTable(customerModel);

        JScrollPane customerScrollPane =
                new JScrollPane(customerTable);

        customerScrollPane.setBounds(
                30,
                200,
                900,
                350
        );

        customerPanel.add(customerIdLabel);
        customerPanel.add(customerIdField);

        customerPanel.add(customerNameLabel);
        customerPanel.add(customerNameField);

        customerPanel.add(createCustomerButton);
        customerPanel.add(deleteCustomerButton);

        customerPanel.add(customerSearchField);
        customerPanel.add(customerSearchButton);

        customerPanel.add(customerScrollPane);

        JPanel accountPanel =
                new JPanel();

        accountPanel.setLayout(null);

        JLabel accountNumberLabel =
                new JLabel("Account Number:");

        accountNumberLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField accountNumberField =
                new JTextField();

        accountNumberField.setBounds(
                170,
                30,
                150,
                25
        );

        JLabel customerIdAccountLabel =
                new JLabel("Customer ID:");

        customerIdAccountLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField customerIdAccountField =
                new JTextField();

        customerIdAccountField.setBounds(
                170,
                70,
                150,
                25
        );

        JLabel balanceLabel =
                new JLabel("Opening Balance:");

        balanceLabel.setBounds(
                30,
                110,
                120,
                25
        );

        JTextField balanceField =
                new JTextField();

        balanceField.setBounds(
                170,
                110,
                150,
                25
        );

        JButton createAccountButton =
                new JButton("Create Account");

        createAccountButton.setBounds(
                30,
                170,
                150,
                30
        );

        JButton deleteAccountButton =
                new JButton("Delete");

        deleteAccountButton.setBounds(
                200,
                170,
                100,
                30
        );

        String[] accountColumns = {
                "Account Number",
                "Customer ID",
                "Balance"
        };

        DefaultTableModel accountModel =
                new DefaultTableModel(
                        accountColumns,
                        0
                );

        JTable accountTable =
                new JTable(accountModel);

        JScrollPane accountScrollPane =
                new JScrollPane(accountTable);

        accountScrollPane.setBounds(
                30,
                240,
                900,
                320
        );

        accountPanel.add(accountNumberLabel);
        accountPanel.add(accountNumberField);

        accountPanel.add(customerIdAccountLabel);
        accountPanel.add(customerIdAccountField);

        accountPanel.add(balanceLabel);
        accountPanel.add(balanceField);

        accountPanel.add(createAccountButton);
        accountPanel.add(deleteAccountButton);

        accountPanel.add(accountScrollPane);

        JPanel transactionPanel =
                new JPanel();

        transactionPanel.setLayout(null);

        JLabel transactionAccountLabel =
                new JLabel("Account Number:");

        transactionAccountLabel.setBounds(
                30,
                30,
                120,
                25
        );

        JTextField transactionAccountField =
                new JTextField();

        transactionAccountField.setBounds(
                170,
                30,
                150,
                25
        );

        JLabel amountLabel =
                new JLabel("Amount:");

        amountLabel.setBounds(
                30,
                70,
                120,
                25
        );

        JTextField amountField =
                new JTextField();

        amountField.setBounds(
                170,
                70,
                150,
                25
        );

        JLabel targetAccountLabel =
                new JLabel("Target Account:");

        targetAccountLabel.setBounds(
                30,
                110,
                120,
                25
        );

        JTextField targetAccountField =
                new JTextField();

        targetAccountField.setBounds(
                170,
                110,
                150,
                25
        );

        JButton depositButton =
                new JButton("Deposit");

        depositButton.setBounds(
                30,
                170,
                100,
                30
        );

        JButton withdrawButton =
                new JButton("Withdraw");

        withdrawButton.setBounds(
                150,
                170,
                100,
                30
        );

        JButton transferButton =
                new JButton("Transfer");

        transferButton.setBounds(
                270,
                170,
                100,
                30
        );

        JButton statementButton =
                new JButton("Mini Statement");

        statementButton.setBounds(
                390,
                170,
                150,
                30
        );

        String[] transactionColumns = {
                "Transaction ID",
                "Account Number",
                "Type",
                "Amount"
        };

        DefaultTableModel transactionModel =
                new DefaultTableModel(
                        transactionColumns,
                        0
                );

        JTable transactionTable =
                new JTable(transactionModel);

        JScrollPane transactionScrollPane =
                new JScrollPane(transactionTable);

        transactionScrollPane.setBounds(
                30,
                240,
                900,
                320
        );

        transactionPanel.add(transactionAccountLabel);
        transactionPanel.add(transactionAccountField);

        transactionPanel.add(amountLabel);
        transactionPanel.add(amountField);

        transactionPanel.add(targetAccountLabel);
        transactionPanel.add(targetAccountField);

        transactionPanel.add(depositButton);
        transactionPanel.add(withdrawButton);
        transactionPanel.add(transferButton);
        transactionPanel.add(statementButton);

        transactionPanel.add(transactionScrollPane);

        tabbedPane.addTab(
                "Customers",
                customerPanel
        );

        tabbedPane.addTab(
                "Accounts",
                accountPanel
        );

        tabbedPane.addTab(
                "Transactions",
                transactionPanel
        );

        frame.add(tabbedPane);

        createCustomerButton.addActionListener(e -> {

            try {

                String id =
                        customerIdField.getText().trim();

                String name =
                        customerNameField.getText().trim();

                if (id.isEmpty() || name.isEmpty()) {

                    throw new Exception(
                            "All customer fields are required."
                    );
                }

                Integer.parseInt(id);

                Customer customer =
                        new Customer(id, name);

                customers.add(customer);

                customerModel.addRow(
                        new Object[]{
                                customer.getCustomerId(),
                                customer.getCustomerName()
                        }
                );

                customerIdField.setText("");
                customerNameField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        createAccountButton.addActionListener(e -> {

            try {

                String accountNumber =
                        accountNumberField.getText().trim();

                String customerId =
                        customerIdAccountField
                                .getText()
                                .trim();

                String balanceText =
                        balanceField.getText().trim();

                if (accountNumber.isEmpty()
                        || customerId.isEmpty()
                        || balanceText.isEmpty()) {

                    throw new Exception(
                            "All account fields are required."
                    );
                }

                double balance =
                        Double.parseDouble(balanceText);

                boolean customerExists = false;

                for (Customer customer : customers) {

                    if (customer.getCustomerId()
                            .equals(customerId)) {

                        customerExists = true;
                        break;
                    }
                }

                if (!customerExists) {

                    throw new Exception(
                            "Customer ID not found."
                    );
                }

                Account account =
                        new Account(
                                accountNumber,
                                customerId,
                                balance
                        );

                accounts.add(account);

                accountModel.addRow(
                        new Object[]{
                                account.getAccountNumber(),
                                account.getCustomerId(),
                                account.getBalance()
                        }
                );

                accountNumberField.setText("");
                customerIdAccountField.setText("");
                balanceField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        customerSearchButton.addActionListener(e -> {

            String searchId =
                    customerSearchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < customerModel.getRowCount();
                 i++) {

                String customerId =
                        customerModel
                                .getValueAt(i, 0)
                                .toString();

                if (customerId.equals(searchId)) {

                    customerTable.setRowSelectionInterval(
                            i,
                            i
                    );

                    found = true;
                    break;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Customer not found."
                );
            }
        });

        deleteCustomerButton.addActionListener(e -> {

            int selectedRow =
                    customerTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a customer first."
                );

                return;
            }

            String customerId =
                    customerModel
                            .getValueAt(selectedRow, 0)
                            .toString();

            customers.removeIf(customer ->
                    customer.getCustomerId()
                            .equals(customerId));

            customerModel.removeRow(selectedRow);
        });

        deleteAccountButton.addActionListener(e -> {

            int selectedRow =
                    accountTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select an account first."
                );

                return;
            }

            String accountNumber =
                    accountModel
                            .getValueAt(selectedRow, 0)
                            .toString();

            accounts.removeIf(account ->
                    account.getAccountNumber()
                            .equals(accountNumber));

            accountModel.removeRow(selectedRow);
        });

        depositButton.addActionListener(e -> {

            try {

                String accountNumber =
                        transactionAccountField
                                .getText()
                                .trim();

                double amount =
                        Double.parseDouble(
                                amountField.getText().trim()
                        );

                if (amount <= 0) {

                    throw new Exception(
                            "Amount must be greater than 0."
                    );
                }

                Account foundAccount = null;

                for (Account account : accounts) {

                    if (account.getAccountNumber()
                            .equals(accountNumber)) {

                        foundAccount = account;
                        break;
                    }
                }

                if (foundAccount == null) {

                    throw new Exception(
                            "Account not found."
                    );
                }

                foundAccount.setBalance(
                        foundAccount.getBalance() + amount
                );

                // Refresh JTable

                for (int i = 0;
                     i < accountModel.getRowCount();
                     i++) {

                    if (accountModel
                            .getValueAt(i, 0)
                            .toString()
                            .equals(accountNumber)) {

                        accountModel.setValueAt(
                                foundAccount.getBalance(),
                                i,
                                2
                        );

                        break;
                    }
                }

                Transaction transaction =
                        new Transaction(
                                "T" + transactionCounter[0]++,
                                accountNumber,
                                "Deposit",
                                amount,
                                "-"
                        );

                transactions.add(transaction);

                transactionModel.addRow(
                        new Object[]{
                                transaction.getTransactionId(),
                                transaction.getAccountNumber(),
                                transaction.getType(),
                                transaction.getAmount()
                        }
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        withdrawButton.addActionListener(e -> {

            try {

                String accountNumber =
                        transactionAccountField
                                .getText()
                                .trim();

                double amount =
                        Double.parseDouble(
                                amountField.getText().trim()
                        );

                Account foundAccount = null;

                for (Account account : accounts) {

                    if (account.getAccountNumber()
                            .equals(accountNumber)) {

                        foundAccount = account;
                        break;
                    }
                }

                if (foundAccount == null) {

                    throw new Exception(
                            "Account not found."
                    );
                }

                if (amount > foundAccount.getBalance()) {

                    throw new Exception(
                            "Insufficient balance."
                    );
                }

                foundAccount.setBalance(
                        foundAccount.getBalance() - amount
                );

                for (int i = 0;
                     i < accountModel.getRowCount();
                     i++) {

                    if (accountModel
                            .getValueAt(i, 0)
                            .toString()
                            .equals(accountNumber)) {

                        accountModel.setValueAt(
                                foundAccount.getBalance(),
                                i,
                                2
                        );

                        break;
                    }
                }

                Transaction transaction =
                        new Transaction(
                                "T" + transactionCounter[0]++,
                                accountNumber,
                                "Withdraw",
                                amount,
                                "-"
                        );

                transactions.add(transaction);

                transactionModel.addRow(
                        new Object[]{
                                transaction.getTransactionId(),
                                transaction.getAccountNumber(),
                                transaction.getType(),
                                transaction.getAmount()
                        }
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        transferButton.addActionListener(e -> {

            try {

                String fromAccountNumber =
                        transactionAccountField
                                .getText()
                                .trim();

                String toAccountNumber =
                        targetAccountField
                                .getText()
                                .trim();

                double amount =
                        Double.parseDouble(
                                amountField.getText().trim()
                        );

                if (amount <= 0) {

                    throw new Exception(
                            "Amount must be greater than 0."
                    );
                }

                Account fromAccount = null;
                Account toAccount = null;

                for (Account account : accounts) {

                    if (account.getAccountNumber()
                            .equals(fromAccountNumber)) {

                        fromAccount = account;
                    }

                    if (account.getAccountNumber()
                            .equals(toAccountNumber)) {

                        toAccount = account;
                    }
                }

                if (fromAccount == null) {

                    throw new Exception(
                            "Source account not found."
                    );
                }

                if (toAccount == null) {

                    throw new Exception(
                            "Target account not found."
                    );
                }

                if (fromAccount.getBalance() < amount) {

                    throw new Exception(
                            "Insufficient balance."
                    );
                }

                fromAccount.setBalance(
                        fromAccount.getBalance() - amount
                );

                toAccount.setBalance(
                        toAccount.getBalance() + amount
                );

                // Refresh JTable

                for (int i = 0;
                     i < accountModel.getRowCount();
                     i++) {

                    String acc =
                            accountModel
                                    .getValueAt(i, 0)
                                    .toString();

                    if (acc.equals(
                            fromAccountNumber)) {

                        accountModel.setValueAt(
                                fromAccount.getBalance(),
                                i,
                                2
                        );
                    }

                    if (acc.equals(
                            toAccountNumber)) {

                        accountModel.setValueAt(
                                toAccount.getBalance(),
                                i,
                                2
                        );
                    }
                }

                Transaction transaction =
                        new Transaction(
                                "T" + transactionCounter[0]++,
                                fromAccountNumber,
                                "Transfer",
                                amount,
                                toAccountNumber
                        );

                transactions.add(transaction);

                transactionModel.addRow(
                        new Object[]{
                                transaction.getTransactionId(),
                                transaction.getAccountNumber(),
                                transaction.getType(),
                                transaction.getAmount()
                        }
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        statementButton.addActionListener(e -> {

            String accountNumber =
                    transactionAccountField
                            .getText()
                            .trim();

            StringBuilder statement =
                    new StringBuilder();

            statement.append(
                    "Mini Statement\n\n"
            );

            boolean found = false;

            for (Transaction transaction
                    : transactions) {

                if (transaction
                        .getAccountNumber()
                        .equals(accountNumber)) {

                    statement.append(
                            transaction.getTransactionId()
                    );

                    statement.append(" | ");

                    statement.append(
                            transaction.getType()
                    );

                    statement.append(" | ");

                    statement.append(
                            transaction.getAmount()
                    );

                    statement.append("\n");

                    found = true;
                }
            }

            if (!found) {

                statement.append(
                        "No transactions found."
                );
            }

            JOptionPane.showMessageDialog(
                    frame,
                    statement.toString()
            );
        });

        frame.setVisible(true);
    }
}
