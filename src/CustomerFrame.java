import java.awt.Button;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class CustomerFrame extends Frame
        implements ActionListener {

    private TextField nameField;
    private TextField phoneField;
    private TextField emailField;
    private TextField addressField;

    private Button registerButton;
    private Button clearButton;

    public CustomerFrame() {

        setTitle("Smart Retail System - Customer Registration");

        setSize(500, 300);

        setLayout(
                new GridLayout(6, 2, 10, 10)
        );

        // Customer Name
        add(new Label("Customer Name:"));

        nameField = new TextField();
        add(nameField);

        // Phone
        add(new Label("Phone Number:"));

        phoneField = new TextField();
        add(phoneField);

        // Email
        add(new Label("Email:"));

        emailField = new TextField();
        add(emailField);

        // Address
        add(new Label("Address:"));

        addressField = new TextField();
        add(addressField);

        // Register Button
        registerButton =
                new Button("Register");

        registerButton.addActionListener(this);

        add(registerButton);

        // Clear Button
        clearButton =
                new Button("Clear");

        clearButton.addActionListener(this);

        add(clearButton);

        // Empty cells
        add(new Label(""));
        add(new Label(""));

        // Window closing
        addWindowListener(
                new WindowAdapter() {

                    @Override
                    public void windowClosing(
                            WindowEvent e) {

                        dispose();
                    }
                }
        );

        setLocationRelativeTo(null);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // REGISTER BUTTON
        if (e.getSource() == registerButton) {

            String name =
                    nameField.getText().trim();

            String phone =
                    phoneField.getText().trim();

            String email =
                    emailField.getText().trim();

            String address =
                    addressField.getText().trim();

            // Basic validation
            if (name.isEmpty() ||
                    phone.isEmpty() ||
                    email.isEmpty() ||
                    address.isEmpty()) {

                showDialog(
                        "Registration Failed",
                        "Please fill all the fields."
                );

                return;
            }

            if (!phone.matches("\\d{10}")) {

                showDialog(
                        "Invalid Phone",
                        "Phone number must contain 10 digits."
                );

                return;
            }

            if (!email.contains("@")) {

                showDialog(
                        "Invalid Email",
                        "Please enter a valid email address."
                );

                return;
            }

            // Create Customer object
            Customer customer =
                    new Customer(
                            1,
                            name,
                            phone,
                            email,
                            address
                    );

            System.out.println(
                    "Customer Registered:"
            );

            System.out.println(customer);

            showDialog(
                    "Registration Successful",
                    "Customer registered successfully."
            );
        }

        // CLEAR BUTTON
        if (e.getSource() == clearButton) {

            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            addressField.setText("");
        }
    }

    private void showDialog(
            String title,
            String message) {

        final Dialog dialog =
                new Dialog(
                        this,
                        title,
                        true
                );

        dialog.setLayout(
                new FlowLayout()
        );

        dialog.setSize(350, 150);

        dialog.add(
                new Label(message)
        );

        Button okButton =
                new Button("OK");

        okButton.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        dialog.dispose();
                    }
                }
        );

        dialog.add(okButton);

        dialog.addWindowListener(
                new WindowAdapter() {

                    @Override
                    public void windowClosing(
                            WindowEvent e) {

                        dialog.dispose();
                    }
                }
        );

        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
    }

    public static void main(String[] args) {

        new CustomerFrame();
    }
}