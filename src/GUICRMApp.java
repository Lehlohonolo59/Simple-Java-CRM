import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * A simple GUI-based Customer Relationship Management (CRM) application.
 * This version uses the Java Swing library to create a graphical interface
 * for managing customer records.
 */
public class GUICRMApp extends JFrame {

    // Main list to store all Customer objects.
    private List<Customer> customers = new ArrayList<>();

    // A simple counter for generating unique customer IDs.
    private static int nextId = 1;

    // GUI components for the input form.
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;

    // GUI component for displaying customer records.
    private JTextArea displayArea;

    /**
     * Constructor for the GUI application. Sets up the main window and all components.
     */
    public GUICRMApp() {
        // Set the title of the window.
        setTitle("Simple GUI CRM");
        // Set the size of the window.
        setSize(800, 600);
        // Set the default close operation.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Center the window on the screen.
        setLocationRelativeTo(null);
        // Use a BorderLayout for the main frame.
        setLayout(new BorderLayout(10, 10));

        // Create the top panel for the input form.
        JPanel inputPanel = createInputPanel();
        // Create the center panel for displaying customers.
        JPanel displayPanel = createDisplayPanel();
        // Create the bottom panel for action buttons.
        JPanel buttonPanel = createButtonPanel();

        // Add the panels to the main frame.
        add(inputPanel, BorderLayout.NORTH);
        add(displayPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates and returns the input form panel.
     * @return The JPanel containing the input fields.
     */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Customer Details"));

        // Initialize input fields.
        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        // Add labels and fields to the panel.
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        return panel;
    }

    /**
     * Creates and returns the panel for displaying customer records.
     * @return The JPanel containing the display area.
     */
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Customer List"));

        // Initialize the text area and wrap it in a scroll pane.
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Creates and returns the panel with the action buttons.
     * @return The JPanel containing the buttons.
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Create buttons and add action listeners to them.
        JButton addButton = new JButton("Add Customer");
        addButton.addActionListener(e -> addCustomer());

        JButton viewButton = new JButton("View All Customers");
        viewButton.addActionListener(e -> viewCustomers());

        JButton clearButton = new JButton("Clear Form");
        clearButton.addActionListener(e -> clearForm());

        // Add buttons to the panel.
        panel.add(addButton);
        panel.add(viewButton);
        panel.add(clearButton);

        return panel;
    }

    /**
     * The main entry point of the application.
     */
    public static void main(String[] args) {
        // Use a SwingUtilities.invokeLater to ensure the GUI is created on the Event Dispatch Thread (EDT).
        SwingUtilities.invokeLater(() -> {
            GUICRMApp app = new GUICRMApp();
            app.setVisible(true); // Make the window visible.
        });
    }

    /**
     * Adds a new customer based on the input fields.
     */
    private void addCustomer() {
        String name = nameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();

        // Simple validation to ensure all fields are filled.
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer newCustomer = new Customer(nextId++, name, email, phone);
        customers.add(newCustomer);
        JOptionPane.showMessageDialog(this, "Customer added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        // Clear the form after adding a customer.
        clearForm();
        // Update the display area.
        viewCustomers();
    }

    /**
     * Displays all customers in the display area.
     */
    private void viewCustomers() {
        if (customers.isEmpty()) {
            displayArea.setText("No customers found.");
        } else {
            StringBuilder sb = new StringBuilder();
            customers.forEach(customer -> sb.append(customer).append("\n"));
            displayArea.setText(sb.toString());
        }
    }

    /**
     * Clears all the input fields in the form.
     */
    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }
}

/**
 * A simple data class representing a Customer.
 * This class is a "Plain Old Java Object" (POJO) with fields,
 * a constructor, and standard getters and setters.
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

    // Getters and Setters for the customer fields.
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Email: %s, Phone: %s", id, name, email, phone);
    }
}
