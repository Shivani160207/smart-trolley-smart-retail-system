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

public class LoginFrame extends Frame implements ActionListener {

    private TextField usernameField;
    private TextField passwordField;

    private Button loginButton;
    private Button clearButton;

    public LoginFrame() {

        setTitle("Smart Retail System - Login");

        setSize(400, 250);

        setLayout(new GridLayout(4, 2, 10, 10));

        // Username
        add(new Label("Username:"));

        usernameField = new TextField();
        add(usernameField);

        // Password
        add(new Label("Password:"));

        passwordField = new TextField();
        passwordField.setEchoChar('*');
        add(passwordField);

        // Login Button
        loginButton = new Button("Login");
        loginButton.addActionListener(this);
        add(loginButton);

        // Clear Button
        clearButton = new Button("Clear");
        clearButton.addActionListener(this);
        add(clearButton);

        // Empty cells
        add(new Label(""));
        add(new Label(""));

        // Window closing
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginButton) {

            String username =
                    usernameField.getText();

            String password =
                    passwordField.getText();

            String adminUsername = System.getenv("SMART_TROLLEY_ADMIN_USER");
            String adminPassword = System.getenv("SMART_TROLLEY_ADMIN_PASSWORD");

            if (adminUsername != null &&
                adminPassword != null &&
                username.equals(adminUsername) &&
                password.equals(adminPassword)) {

                showDialog(
                        "Login Successful",
                        "Welcome to Smart Retail System."
                );
                // Open Main Screen
                new MainFrame();

                // Close Login Screen
                dispose();

            } else {

                showDialog(
                        "Login Failed",
                        "Invalid username or password."
                );
            }
        }

        if (e.getSource() == clearButton) {

            usernameField.setText("");
            passwordField.setText("");
        }
    }

    private void showDialog(
            String title,
            String message) {

        final Dialog dialog =
                new Dialog(this, title, true);

        dialog.setLayout(
                new FlowLayout()
        );

        dialog.setSize(300, 150);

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

        new LoginFrame();
    }
}