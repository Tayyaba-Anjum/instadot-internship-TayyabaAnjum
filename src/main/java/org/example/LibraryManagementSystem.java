package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LibraryManagementSystem {

    public static void openDashboard() {

        JFrame frame = new JFrame("Library Management System");

        frame.setSize(900, 600);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Book ID
        JLabel idLabel = new JLabel("Book ID:");
        idLabel.setBounds(30, 30, 100, 25);

        JTextField idField = new JTextField();
        idField.setBounds(140, 30, 150, 25);

        // Book Name
        JLabel nameLabel = new JLabel("Book Name:");
        nameLabel.setBounds(30, 70, 100, 25);

        JTextField nameField = new JTextField();
        nameField.setBounds(140, 70, 150, 25);

        // Author
        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(30, 110, 100, 25);

        JTextField authorField = new JTextField();
        authorField.setBounds(140, 110, 150, 25);

        frame.add(idLabel);
        frame.add(idField);

        frame.add(nameLabel);
        frame.add(nameField);

        frame.add(authorLabel);
        frame.add(authorField);

        // Buttons
        JButton addButton = new JButton("Add");
        addButton.setBounds(30, 170, 80, 30);

        JButton updateButton = new JButton("Update");
        updateButton.setBounds(120, 170, 90, 30);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(220, 170, 90, 30);

// Search
        JLabel searchLabel = new JLabel("Search Book:");
        searchLabel.setBounds(350, 170, 100, 30);

        JTextField searchField = new JTextField();
        searchField.setBounds(450, 170, 150, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(610, 170, 90, 30);

        frame.add(addButton);
        frame.add(updateButton);
        frame.add(deleteButton);
        frame.add(searchLabel);
        frame.add(searchField);
        frame.add(searchButton);

// Table
        String[] columns = {
                "Book ID",
                "Book Name",
                "Author"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        JTable bookTable =
                new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(bookTable);

        scrollPane.setBounds(30, 230, 800, 250);

        frame.add(scrollPane);

        addButton.addActionListener(e -> {

            try {

                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String author = authorField.getText().trim();

                if (id.isEmpty()
                        || name.isEmpty()
                        || author.isEmpty()) {

                    throw new Exception(
                            "All fields are required."
                    );
                }

                try {
                    Integer.parseInt(id);
                } catch (NumberFormatException ex) {

                    throw new Exception(
                            "Book ID must be numeric."
                    );
                }

                Book book = new Book(
                        id,
                        name,
                        author
                );

                model.addRow(new Object[]{
                        book.getId(),
                        book.getName(),
                        book.getAuthor()
                });

                idField.setText("");
                nameField.setText("");
                authorField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                );
            }
        });

        bookTable.getSelectionModel().addListSelectionListener(e -> {

            int selectedRow = bookTable.getSelectedRow();

            if (selectedRow != -1) {

                idField.setText(
                        model.getValueAt(selectedRow, 0).toString()
                );

                nameField.setText(
                        model.getValueAt(selectedRow, 1).toString()
                );

                authorField.setText(
                        model.getValueAt(selectedRow, 2).toString()
                );
            }
        });

        updateButton.addActionListener(e -> {

            int selectedRow = bookTable.getSelectedRow();

            if (selectedRow != -1) {

                model.setValueAt(
                        idField.getText(),
                        selectedRow,
                        0
                );

                model.setValueAt(
                        nameField.getText(),
                        selectedRow,
                        1
                );

                model.setValueAt(
                        authorField.getText(),
                        selectedRow,
                        2
                );

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a book to update."
                );
            }
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = bookTable.getSelectedRow();

            if (selectedRow != -1) {

                model.removeRow(selectedRow);

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a book to delete."
                );
            }
        });

        searchButton.addActionListener(e -> {

            String searchBook =
                    searchField.getText().trim();

            boolean found = false;

            for (int i = 0;
                 i < model.getRowCount();
                 i++) {

                String bookName =
                        model.getValueAt(i, 1).toString();

                if (bookName.equalsIgnoreCase(
                        searchBook)) {

                    bookTable.setRowSelectionInterval(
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
                        "Book not found."
                );
            }
        });

        frame.setVisible(true);
    }
}
