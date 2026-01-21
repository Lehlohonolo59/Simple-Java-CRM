import javax.swing.*;
import javax.swing.table.DefaultTableModel; // NEW: Required for the table
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GUICRMApp extends JFrame {

    private List<Customer> customers = new ArrayList<>();
    private static int nextId = 1;
    private static final String FILE_NAME = "customers.csv";

    private JTextField nameField, emailField, phoneField;

    // NEW: Table components instead of JTextArea
    private JTable customerTable;
    private DefaultTableModel tableModel;

    public GUICRMApp() {
        setTitle("Professional Java CRM");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Use BorderLayout to organize the screen regions
        setLayout(new BorderLayout(10, 10));

        // Load data first
        loadFromCSV();

        // Add panels to the frame
        add(createInputPanel(), BorderLayout.NORTH);
        add(createDisplayPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        // Populate the table with loaded data
        refreshTable();
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Customer Registration"));

        // Adding padding around the input area
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                panel.getBorder()
        ));

        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        panel.add(new JLabel("Full Name:")); panel.add(nameField);
        panel.add(new JLabel("Email Address:")); panel.add(emailField);
        panel.add(new JLabel("Phone Number:")); panel.add(phoneField);

        return panel;
    }

    /**
     * Creates a JTable to display customer data professionally.
     */
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Customer Database"));

        // Define column headers
        String[] columns = {"ID", "Name", "Email", "Phone"};

        // Initialize the model (0 rows to start)
        tableModel = new DefaultTableModel(columns, 0);
        customerTable = new JTable(tableModel);

        // Prevent users from editing the cells directly by double-clicking
        customerTable.setDefaultEditor(Object.class, null);

        // Put the table inside a JScrollPane so it can handle many records
        JScrollPane scrollPane = new JScrollPane(customerTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton addButton = new JButton("Add Customer");
        addButton.addActionListener(e -> addCustomer());

        JButton clearButton = new JButton("Clear Form");
        clearButton.addActionListener(e -> clearForm());

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> deleteCustomer());
        panel.add(deleteButton);

        panel.add(addButton);
        panel.add(clearButton);

        return panel;
    }

    private void addCustomer() {
        String name = nameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer newCustomer = new Customer(nextId++, name, email, phone);
        customers.add(newCustomer);

        saveToCSV();
        refreshTable(); // Update the table view
        clearForm();
        JOptionPane.showMessageDialog(this, "Customer added!");
    }

    private void deleteCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow != -1) {
            // Remove from the ArrayList using the index from the table
            customers.remove(selectedRow);
            // Update the file and the UI
            saveToCSV();
            refreshTable();
            JOptionPane.showMessageDialog(this, "Customer deleted.");
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
        }
    }

    /**
     * Refreshes the JTable by clearing it and re-adding all customers from the list.
     */
    private void refreshTable() {
        // Clear all existing rows in the table model
        tableModel.setRowCount(0);

        // Add each customer as a new row
        for (Customer c : customers) {
            Object[] row = {c.getId(), c.getName(), c.getEmail(), c.getPhone()};
            tableModel.addRow(row);
        }
    }

    private void saveToCSV() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Customer c : customers) {
                writer.println(c.getId() + "," + c.getName() + "," + c.getEmail() + "," + c.getPhone());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromCSV() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    customers.add(new Customer(id, parts[1], parts[2], parts[3]));
                    if (id >= nextId) nextId = id + 1;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUICRMApp().setVisible(true));
    }
}

/**
 * A simple data class representing a Customer.
 * This class must be present for the GUICRMApp to recognize 'Customer' objects.
 */
class Customer {
    private int id;
    private String name;
    private String email;
    private String phone;

    public Customer(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters are required for the JTable to pull data
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Email: %s, Phone: %s", id, name, email, phone);
    }
}