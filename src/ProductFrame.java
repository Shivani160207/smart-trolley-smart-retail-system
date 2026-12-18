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

public class ProductFrame extends Frame
        implements ActionListener {

    private TextField idField;
    private TextField nameField;
    private TextField priceField;
    private TextField weightField;
    private TextField stockField;
    private TextField barcodeField;

    private Button registerButton;
    private Button clearButton;

    public ProductFrame() {

        setTitle("Smart Retail System - Product Registration");

        setSize(550, 350);

        setLayout(
                new GridLayout(8, 2, 10, 10)
        );

        // Product ID
        add(new Label("Product ID:"));

        idField = new TextField();
        add(idField);

        // Product Name
        add(new Label("Product Name:"));

        nameField = new TextField();
        add(nameField);

        // Price
        add(new Label("Price:"));

        priceField = new TextField();
        add(priceField);

        // Weight
        add(new Label("Weight (grams):"));

        weightField = new TextField();
        add(weightField);

        // Stock
        add(new Label("Stock:"));

        stockField = new TextField();
        add(stockField);

        // Barcode
        add(new Label("Barcode:"));

        barcodeField = new TextField();
        add(barcodeField);

        // Register
        registerButton =
                new Button("Register Product");

        registerButton.addActionListener(this);

        add(registerButton);

        // Clear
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

        if (e.getSource() == registerButton) {

            String id =
                    idField.getText().trim();

            String name =
                    nameField.getText().trim();

            String priceText =
                    priceField.getText().trim();

            String weightText =
                    weightField.getText().trim();

            String stockText =
                    stockField.getText().trim();

            String barcode =
                    barcodeField.getText().trim();

            // Empty field validation
            if (id.isEmpty() ||
                    name.isEmpty() ||
                    priceText.isEmpty() ||
                    weightText.isEmpty() ||
                    stockText.isEmpty() ||
                    barcode.isEmpty()) {

                showDialog(
                        "Registration Failed",
                        "Please fill all the fields."
                );

                return;
            }

            try {

                double price =
                        Double.parseDouble(priceText);

                double weight =
                        Double.parseDouble(weightText);

                int stock =
                        Integer.parseInt(stockText);

                // Numeric validation
                if (price < 0) {

                    showDialog(
                            "Invalid Price",
                            "Price cannot be negative."
                    );

                    return;
                }

                if (weight <= 0) {

                    showDialog(
                            "Invalid Weight",
                            "Weight must be greater than zero."
                    );

                    return;
                }

                if (stock < 0) {

                    showDialog(
                            "Invalid Stock",
                            "Stock cannot be negative."
                    );

                    return;
                }

                // Create Product object
                Product product =
                        new Product(
                                id,
                                name,
                                price,
                                weight,
                                stock,
                                barcode
                        );

                System.out.println(
                        "Product Registered:"
                );

                System.out.println(product);

                showDialog(
                        "Registration Successful",
                        "Product registered successfully."
                );

            } catch (NumberFormatException ex) {

                showDialog(
                        "Invalid Input",
                        "Price, weight and stock must be numeric."
                );
            }
        }

        // CLEAR BUTTON
        if (e.getSource() == clearButton) {

            idField.setText("");
            nameField.setText("");
            priceField.setText("");
            weightField.setText("");
            stockField.setText("");
            barcodeField.setText("");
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

        new ProductFrame();
    }
}