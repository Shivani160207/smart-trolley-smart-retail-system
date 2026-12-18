import java.awt.Button;
import java.awt.Choice;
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

public class PurchaseFrame extends Frame
        implements ActionListener {

    private TextField customerNameField;
    private TextField quantityField;

    private Choice productChoice;
    private Choice paymentChoice;

    private Button purchaseButton;
    private Button clearButton;

    public PurchaseFrame() {

        setTitle("Smart Retail System - Purchase");

        setSize(500, 300);

        setLayout(
                new GridLayout(6, 2, 10, 10)
        );

        // Customer Name
        add(new Label("Customer Name:"));

        customerNameField = new TextField();
        add(customerNameField);

        // Product
        add(new Label("Select Product:"));

        productChoice = new Choice();

        productChoice.add("Milk - Rs.50");
        productChoice.add("Bread - Rs.40");
        productChoice.add("Soap - Rs.35");

        add(productChoice);

        // Quantity
        add(new Label("Quantity:"));

        quantityField = new TextField();
        add(quantityField);

        // Payment Method
        add(new Label("Payment Method:"));

        paymentChoice = new Choice();

        paymentChoice.add("UPI");
        paymentChoice.add("Cash");
        paymentChoice.add("Card");

        add(paymentChoice);

        // Purchase Button
        purchaseButton =
                new Button("Complete Purchase");

        purchaseButton.addActionListener(this);

        add(purchaseButton);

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

        // COMPLETE PURCHASE
        if (e.getSource() == purchaseButton) {

            String customerName =
                    customerNameField
                            .getText()
                            .trim();

            String quantityText =
                    quantityField
                            .getText()
                            .trim();

            String selectedProduct =
                    productChoice
                            .getSelectedItem();

            String paymentMethod =
                    paymentChoice
                            .getSelectedItem();

            // Validate customer
            if (customerName.isEmpty()) {

                showDialog(
                        "Invalid Customer",
                        "Please enter customer name."
                );

                return;
            }

            // Validate quantity
            if (quantityText.isEmpty()) {

                showDialog(
                        "Invalid Quantity",
                        "Please enter quantity."
                );

                return;
            }

            try {

                int quantity =
                        Integer.parseInt(
                                quantityText
                        );

                if (quantity <= 0) {

                    showDialog(
                            "Invalid Quantity",
                            "Quantity must be greater than zero."
                    );

                    return;
                }

                // --------------------------------
                // CREATE CUSTOMER
                // --------------------------------

                Customer customer =
                        new Customer(
                                1,
                                customerName,
                                "9876543210",
                                "customer@gmail.com",
                                "Bangalore"
                        );

                // --------------------------------
                // CREATE PRODUCT
                // --------------------------------

                Product product;

                if (selectedProduct.startsWith("Milk")) {

                    product =
                            new Product(
                                    "P001",
                                    "Milk",
                                    50.0,
                                    500.0,
                                    20,
                                    "8880003770108"
                            );

                } else if (
                        selectedProduct.startsWith("Bread")) {

                    product =
                            new Product(
                                    "P002",
                                    "Bread",
                                    40.0,
                                    400.0,
                                    15,
                                    "923123424327"
                            );

                } else {

                    product =
                            new Product(
                                    "P003",
                                    "Soap",
                                    35.0,
                                    100.0,
                                    30,
                                    "123456789012345"
                            );
                }

                // --------------------------------
                // CREATE PURCHASE
                // --------------------------------

                Purchase purchase =
                        new Purchase(
                                1,
                                customer,
                                paymentMethod
                        );

                // Add product according to quantity
                for (int i = 0; i < quantity; i++) {

                    purchase.addProduct(product);
                }

                // --------------------------------
                // DISPLAY PURCHASE
                // --------------------------------

                System.out.println(
                        "\nPurchase Created:"
                );

                System.out.println(
                        purchase
                );

                System.out.println(
                        "Purchase Total: Rs."
                                + purchase.getTotalAmount()
                );

                System.out.println(
                        "Payment Method: "
                                + paymentMethod
                );

                showDialog(
                        "Purchase Successful",
                        "Purchase completed successfully.\n"
                                + "Total: Rs."
                                + purchase.getTotalAmount()
                );

            } catch (NumberFormatException ex) {

                showDialog(
                        "Invalid Quantity",
                        "Quantity must be a number."
                );
            }
        }

        // CLEAR BUTTON
        if (e.getSource() == clearButton) {

            customerNameField.setText("");

            quantityField.setText("");

            productChoice.select(0);

            paymentChoice.select(0);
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

        dialog.setSize(350, 180);

        // Handle multiline message
        String[] lines =
                message.split("\n");

        for (String line : lines) {

            dialog.add(
                    new Label(line)
            );
        }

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

        new PurchaseFrame();
    }
}