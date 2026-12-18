import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class TrolleyGUI extends JFrame {

    // =========================================================
    // COLORS
    // =========================================================

    private final Color BACKGROUND =
            new Color(245, 247, 250);

    private final Color CARD =
            Color.WHITE;

    private final Color PRIMARY =
            new Color(35, 55, 75);

    private final Color SECONDARY =
            new Color(70, 90, 110);

    private final Color SUCCESS =
            new Color(30, 140, 80);

    private final Color DANGER =
            new Color(190, 55, 55);


    // =========================================================
    // BARCODE
    // =========================================================

    private JTextField barcodeField;
    private JButton searchButton;


    // =========================================================
    // PRODUCT
    // =========================================================

    private JLabel productName;
    private JLabel productPrice;
    private JLabel productWeight;


    // =========================================================
    // WEIGHT
    // =========================================================

    private JTextField actualWeightField;
    private JButton verifyButton;
    private JLabel verificationStatus;


    // =========================================================
    // CART
    // =========================================================

    private JButton addToCartButton;
    private JButton checkoutButton;

    private JTextArea cartArea;
    private JLabel totalLabel;


    // =========================================================
    // BACKEND
    // =========================================================

    private ProductRepository repository;
    private Cart cart;

    private Product currentProduct;


    // =========================================================
    // AUTOMATIC BARCODE LISTENER
    // =========================================================

    private Timer barcodeTimer;

    private String lastBarcode = "";


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public TrolleyGUI() {
        DatabaseSetup.initialize();

        repository =
                new ProductRepository();

        cart =
                new Cart();

        createGUI();

        // Start automatic barcode checking
        startBarcodeListener();
    }


    // =========================================================
    // CREATE GUI
    // =========================================================

    private void createGUI() {

        setTitle(
                "Smart Autonomous Trolley"
        );

        setSize(
                1100,
                700
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);


        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                20,
                                20
                        )
                );

        mainPanel.setBackground(
                BACKGROUND
        );

        mainPanel.setBorder(
                new EmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );


        // =====================================================
        // HEADER
        // =====================================================

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                BACKGROUND
        );


        JLabel title =
                new JLabel(
                        "SMART AUTONOMOUS TROLLEY"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        title.setForeground(
                PRIMARY
        );


        JLabel status =
                new JLabel(
                        "● READY"
                );

        status.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        status.setForeground(
                SUCCESS
        );


        header.add(
                title,
                BorderLayout.WEST
        );

        header.add(
                status,
                BorderLayout.EAST
        );


        mainPanel.add(
                header,
                BorderLayout.NORTH
        );


        // =====================================================
        // CENTER
        // =====================================================

        JPanel centerPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                20,
                                0
                        )
                );

        centerPanel.setBackground(
                BACKGROUND
        );


        centerPanel.add(
                createScannerPanel()
        );

        centerPanel.add(
                createCartPanel()
        );


        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );


        setContentPane(
                mainPanel
        );
    }


    // =========================================================
    // SCANNER PANEL
    // =========================================================

    private JPanel createScannerPanel() {

        JPanel panel =
                new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setBackground(
                CARD
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        220,
                                        225,
                                        230
                                )
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );


        // =====================================================
        // TITLE
        // =====================================================

        JLabel title =
                new JLabel(
                        "PRODUCT SCANNER"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        title.setForeground(
                PRIMARY
        );

        panel.add(
                title
        );

        panel.add(
                Box.createVerticalStrut(
                        20
                )
        );


        // =====================================================
        // BARCODE LABEL
        // =====================================================

        JLabel barcodeLabel =
                new JLabel(
                        "Barcode / Product ID"
                );

        barcodeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        panel.add(
                barcodeLabel
        );

        panel.add(
                Box.createVerticalStrut(
                        8
                )
        );


        // =====================================================
        // BARCODE FIELD
        // =====================================================

        barcodeField =
                new JTextField();

        barcodeField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        barcodeField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        40
                )
        );

        panel.add(
                barcodeField
        );

        panel.add(
                Box.createVerticalStrut(
                        10
                )
        );


        // =====================================================
        // SEARCH BUTTON
        // =====================================================

        searchButton =
                new JButton(
                        "SEARCH PRODUCT"
                );

        styleButton(
                searchButton,
                PRIMARY
        );

        panel.add(
                searchButton
        );


        panel.add(
                Box.createVerticalStrut(
                        20
                )
        );


        // =====================================================
        // PRODUCT INFORMATION
        // =====================================================

        JLabel productTitle =
                new JLabel(
                        "PRODUCT INFORMATION"
                );

        productTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        productTitle.setForeground(
                PRIMARY
        );

        panel.add(
                productTitle
        );

        panel.add(
                Box.createVerticalStrut(
                        10
                )
        );


        productName =
                new JLabel(
                        "Product: -"
                );

        productPrice =
                new JLabel(
                        "Price: -"
                );

        productWeight =
                new JLabel(
                        "Expected Weight: -"
                );


        productName.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        productPrice.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        productWeight.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );


        panel.add(
                productName
        );

        panel.add(
                Box.createVerticalStrut(
                        7
                )
        );

        panel.add(
                productPrice
        );

        panel.add(
                Box.createVerticalStrut(
                        7
                )
        );

        panel.add(
                productWeight
        );


        panel.add(
                Box.createVerticalStrut(
                        25
                )
        );


        // =====================================================
        // WEIGHT VERIFICATION
        // =====================================================

        JLabel weightTitle =
                new JLabel(
                        "WEIGHT VERIFICATION"
                );

        weightTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        weightTitle.setForeground(
                PRIMARY
        );

        panel.add(
                weightTitle
        );

        panel.add(
                Box.createVerticalStrut(
                        10
                )
        );


        JLabel actualLabel =
                new JLabel(
                        "Actual Weight (grams)"
                );

        actualLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        panel.add(
                actualLabel
        );

        panel.add(
                Box.createVerticalStrut(
                        8
                )
        );


        actualWeightField =
                new JTextField();

        actualWeightField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        actualWeightField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        40
                )
        );

        panel.add(
                actualWeightField
        );


        panel.add(
                Box.createVerticalStrut(
                        10
                )
        );


        // =====================================================
        // VERIFY BUTTON
        // =====================================================

        verifyButton =
                new JButton(
                        "VERIFY WEIGHT"
                );

        styleButton(
                verifyButton,
                SECONDARY
        );

        panel.add(
                verifyButton
        );


        panel.add(
                Box.createVerticalStrut(
                        10
                )
        );


        // =====================================================
        // VERIFICATION STATUS
        // =====================================================

        verificationStatus =
                new JLabel(
                        "Status: Waiting for product"
                );

        verificationStatus.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        verificationStatus.setForeground(
                SECONDARY
        );

        panel.add(
                verificationStatus
        );


        panel.add(
                Box.createVerticalStrut(
                        15
                )
        );


        // =====================================================
        // ADD TO CART
        // =====================================================

        addToCartButton =
                new JButton(
                        "ADD TO CART"
                );

        styleButton(
                addToCartButton,
                SUCCESS
        );

        addToCartButton.setEnabled(
                false
        );

        panel.add(
                addToCartButton
        );


        // =====================================================
        // ACTION LISTENERS
        // =====================================================

        searchButton.addActionListener(
                e -> searchProduct()
        );


        verifyButton.addActionListener(
                e -> verifyWeight()
        );


        addToCartButton.addActionListener(
                e -> addCurrentProduct()
        );


        barcodeField.addActionListener(
                e -> searchProduct()
        );


        return panel;
    }


    // =========================================================
    // CART PANEL
    // =========================================================

    private JPanel createCartPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                0,
                                15
                        )
                );

        panel.setBackground(
                CARD
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(
                                        220,
                                        225,
                                        230
                                )
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );


        JLabel title =
                new JLabel(
                        "SHOPPING CART"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        title.setForeground(
                PRIMARY
        );


        panel.add(
                title,
                BorderLayout.NORTH
        );


        // =====================================================
        // CART AREA
        // =====================================================

        cartArea =
                new JTextArea(
                        "No items yet."
                );

        cartArea.setEditable(
                false
        );

        cartArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        16
                )
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        cartArea
                );


        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =====================================================
        // BOTTOM
        // =====================================================

        JPanel bottom =
                new JPanel();

        bottom.setLayout(
                new BoxLayout(
                        bottom,
                        BoxLayout.Y_AXIS
                )
        );

        bottom.setBackground(
                CARD
        );


        totalLabel =
                new JLabel(
                        "TOTAL: ₹0.00"
                );

        totalLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        totalLabel.setForeground(
                PRIMARY
        );

        totalLabel.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );


        checkoutButton =
                new JButton(
                        "CHECKOUT"
                );

        styleButton(
                checkoutButton,
                PRIMARY
        );

        checkoutButton.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );


        bottom.add(
                totalLabel
        );

        bottom.add(
                Box.createVerticalStrut(
                        15
                )
        );

        bottom.add(
                checkoutButton
        );


        panel.add(
                bottom,
                BorderLayout.SOUTH
        );


        checkoutButton.addActionListener(
                e -> checkout()
        );


        return panel;
    }


    // =========================================================
    // BUTTON STYLE
    // =========================================================

    private void styleButton(
            JButton button,
            Color color) {

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setForeground(
                Color.WHITE
        );

        button.setBackground(
                color
        );

        button.setFocusPainted(
                false
        );

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        20,
                        10,
                        20
                )
        );
    }


    // =========================================================
    // AUTOMATIC BARCODE LISTENER
    // =========================================================

    private void startBarcodeListener() {

        barcodeTimer =
                new Timer(
                        500,
                        e -> checkScannedBarcode()
                );


        barcodeTimer.start();
    }


    // =========================================================
    // CHECK /LATEST
    // =========================================================

    private void checkScannedBarcode() {

        try {

            URL url =
                    new URL(
                            "http://localhost:8080/latest"
                    );


            HttpURLConnection connection =
                    (HttpURLConnection)
                            url.openConnection();


            connection.setRequestMethod(
                    "GET"
            );


            connection.setConnectTimeout(
                    1000
            );


            connection.setReadTimeout(
                    1000
            );


            int responseCode =
                    connection.getResponseCode();


            if (responseCode != 200) {

                connection.disconnect();

                return;
            }


            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()
                            )
                    );


            String response =
                    reader.readLine();


            reader.close();

            connection.disconnect();


            if (response == null) {

                return;
            }


            response =
                    response.trim();


            if (response.isEmpty()) {

                return;
            }


            // Expected:
            //
            // P001|Milk|50.0|500.0|8880003770108


            String[] parts =
                    response.split(
                            "\\|"
                    );


            if (parts.length < 5) {

                return;
            }


            String barcode =
                    parts[4].trim();


            if (barcode.isEmpty()) {

                return;
            }


            // Prevent processing the same scan
            // repeatedly every 500 ms.

            if (barcode.equals(
                    lastBarcode)) {

                return;
            }


            lastBarcode =
                    barcode;


            // Update GUI on Swing thread

            SwingUtilities.invokeLater(
                    () -> {

                        barcodeField.setText(
                                barcode
                        );


                        // Automatically search
                        // the scanned product.

                        searchProduct();
                    }
            );


        } catch (Exception ignored) {

            // Server may temporarily be unavailable.
            // GUI continues normally.
        }
    }


    // =========================================================
    // SEARCH PRODUCT
    // =========================================================

    private void searchProduct() {

        String input =
                barcodeField
                        .getText()
                        .trim();


        if (input.isEmpty()) {

            return;
        }


        Product product =
                repository.findProduct(
                        input
                );


        if (product == null) {

            currentProduct =
                    null;


            addToCartButton.setEnabled(
                    false
            );


            productName.setText(
                    "Product: NOT FOUND"
            );


            productPrice.setText(
                    "Price: -"
            );


            productWeight.setText(
                    "Expected Weight: -"
            );


            verificationStatus.setText(
                    "Status: Product not found"
            );


            verificationStatus.setForeground(
                    DANGER
            );


            return;
        }


        // =====================================================
        // PRODUCT FOUND
        // =====================================================

        currentProduct =
                product;


        addToCartButton.setEnabled(
                false
        );


        productName.setText(
                "Product: " +
                        product.getName()
        );


        productPrice.setText(
                String.format(
                        "Price: ₹%.2f",
                        product.getPrice()
                )
        );


        productWeight.setText(
                String.format(
                        "Expected Weight: %.2fg",
                        product.getWeight()
                )
        );


        actualWeightField.setText(
                ""
        );


        verificationStatus.setText(
                "Status: Enter actual weight and verify"
        );


        verificationStatus.setForeground(
                SECONDARY
        );
    }


    // =========================================================
    // VERIFY WEIGHT
    // =========================================================

    private void verifyWeight() {

        if (currentProduct == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please scan/search a product first.",
                    "No Product",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        String text =
                actualWeightField
                        .getText()
                        .trim();


        if (text.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the actual weight.",
                    "Missing Weight",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        try {

            double actualWeight =
                    Double.parseDouble(
                            text
                    );


            if (actualWeight < 0) {

                throw new NumberFormatException();
            }


            boolean valid =
                    WeightVerifier.verify(
                            currentProduct,
                            actualWeight
                    );


            verificationStatus.setText(
                    WeightVerifier.getMessage(
                            currentProduct,
                            actualWeight
                    )
            );


            if (valid) {

                verificationStatus.setForeground(
                        SUCCESS
                );


                addToCartButton.setEnabled(
                        true
                );

            } else {

                verificationStatus.setForeground(
                        DANGER
                );


                addToCartButton.setEnabled(
                        false
                );
            }


        } catch (
                NumberFormatException ex) {

            verificationStatus.setText(
                    "Status: Invalid weight"
            );


            verificationStatus.setForeground(
                    DANGER
            );


            addToCartButton.setEnabled(
                    false
            );


            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid weight.",
                    "Invalid Weight",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================================================
    // ADD CURRENT PRODUCT
    // =========================================================

    private void addCurrentProduct() {

        if (currentProduct == null) {

            return;
        }


        if (currentProduct.getStock() <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "This product is out of stock.",
                    "Out of Stock",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        cart.addProduct(
                currentProduct
        );


        updateCartDisplay();


        verificationStatus.setText(
                "Status: Product added to cart ✓"
        );


        verificationStatus.setForeground(
                SUCCESS
        );


        barcodeField.setText(
                ""
        );


        actualWeightField.setText(
                ""
        );


        currentProduct =
                null;


        addToCartButton.setEnabled(
                false
        );


        productName.setText(
                "Product: -"
        );


        productPrice.setText(
                "Price: -"
        );


        productWeight.setText(
                "Expected Weight: -"
        );
    }


    // =========================================================
    // UPDATE CART
    // =========================================================

    private void updateCartDisplay() {

        if (cart.getItems().isEmpty()) {

            cartArea.setText(
                    "No items yet."
            );


            totalLabel.setText(
                    "TOTAL: ₹0.00"
            );


            return;
        }


        StringBuilder text =
                new StringBuilder();


        for (CartItem item :
                cart.getItems()) {

            Product product =
                    item.getProduct();


            text.append(
                    String.format(
                            "%-15s x%-3d ₹%.2f%n",
                            product.getName(),
                            item.getQuantity(),
                            item.getTotalPrice()
                    )
            );
        }


        text.append(
                "\n-------------------------\n"
        );


        text.append(
                String.format(
                        "TOTAL: ₹%.2f",
                        cart.calculateTotal()
                )
        );


        cartArea.setText(
                text.toString()
        );


        totalLabel.setText(
                String.format(
                        "TOTAL: ₹%.2f",
                        cart.calculateTotal()
                )
        );
    }


    // =========================================================
    // CHECKOUT
    // =========================================================

    private void checkout() {

        if (cart.getItems().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Your cart is empty.",
                    "Empty Cart",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        showPaymentDialog(
                cart.calculateTotal()
        );
    }


    // =========================================================
    // PAYMENT DIALOG
    // =========================================================

    private void showPaymentDialog(
            double total) {

        JDialog paymentDialog =
                new JDialog(
                        this,
                        "Payment",
                        true
                );


        paymentDialog.setSize(
                420,
                330
        );


        paymentDialog.setLocationRelativeTo(
                this
        );


        JPanel panel =
                new JPanel();


        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );


        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );


        JLabel title =
                new JLabel(
                        "PAYMENT"
                );


        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );


        JLabel amount =
                new JLabel(
                        String.format(
                                "Amount: ₹%.2f",
                                total
                        )
                );


        amount.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );


        JLabel method =
                new JLabel(
                        "Select Payment Method:"
                );


        JRadioButton upi =
                new JRadioButton(
                        "UPI",
                        true
                );


        JRadioButton card =
                new JRadioButton(
                        "Card"
                );


        JRadioButton cash =
                new JRadioButton(
                        "Cash"
                );


        ButtonGroup group =
                new ButtonGroup();


        group.add(
                upi
        );


        group.add(
                card
        );


        group.add(
                cash
        );


        JButton payButton =
                new JButton(
                        String.format(
                                "PAY ₹%.2f",
                                total
                        )
                );


        styleButton(
                payButton,
                SUCCESS
        );


        panel.add(
                title
        );


        panel.add(
                Box.createVerticalStrut(
                        15
                )
        );


        panel.add(
                amount
        );


        panel.add(
                Box.createVerticalStrut(
                        15
                )
        );


        panel.add(
                method
        );


        panel.add(
                upi
        );


        panel.add(
                card
        );


        panel.add(
                cash
        );


        panel.add(
                Box.createVerticalStrut(
                        15
                )
        );


        panel.add(
                payButton
        );


        // =====================================================
        // PAYMENT BUTTON
        // =====================================================

        payButton.addActionListener(
                e -> {

                    String selectedMethod;


                    if (upi.isSelected()) {

                        selectedMethod =
                                "UPI";

                    } else if (
                            card.isSelected()) {

                        selectedMethod =
                                "Card";

                    } else {

                        selectedMethod =
                                "Cash";
                    }


                    paymentDialog.dispose();


                    // =================================================
                    // PAYMENT SUCCESS
                    // =================================================

                    JOptionPane.showMessageDialog(
                            this,
                            String.format(
                                    "✓ PAYMENT SUCCESSFUL%n%n"
                                            + "Payment Method: %s%n"
                                            + "Amount Paid: ₹%.2f",
                                    selectedMethod,
                                    total
                            ),
                            "Payment Complete",
                            JOptionPane.INFORMATION_MESSAGE
                    );


                    // =================================================
                    // CREATE PDF E-BILL
                    // =================================================

                    String pdfPath =
                            PdfBillService.saveBillAsPDF(
                                    cart,
                                    selectedMethod
                            );
                    // =================================================
                    // RECORD PURCHASE HISTORY
                    // =================================================

                    int purchaseId =
                            PurchaseHistory.recordPurchase(
                                    cart,
                                    selectedMethod
                            );
                    Customer currentCustomer = new Customer(
                            1,
                            "Shivani",
                            "9876543210",
                            "shivani@gmail.com",
                            "Bangalore"
                    );

                    Purchase currentPurchase = new Purchase(
                            purchaseId,
                            currentCustomer,
                            selectedMethod
                    );

                    for (CartItem item : cart.getItems()) {
                        currentPurchase.addProduct(item.getProduct());
                    }

                    System.out.println("OOP Purchase Object Created");
                    System.out.println(currentPurchase);
                    System.out.println(
                            "OOP Purchase Total: Rs."
                                    + currentPurchase.getTotalAmount()
                    );
                    // Week 10 - Recommendation History
                    RecommendationHistory recommendationHistory =
                            new RecommendationHistory();

                    for (CartItem item : cart.getItems()) {

                        Product product = item.getProduct();

                        if (product != null) {

                            String recommendation =
                                    "Recommended " +
                                            product.getName() +
                                            " based on previous purchase";

                            recommendationHistory.addRecommendation(
                                    recommendation
                            );
                        }
                    }

                    recommendationHistory.displayHistory();

                    recommendationHistory.exportToCSV(
                            "RecommendationHistory.csv"
                    );

                    // =================================================
                    // WEEK 12 - RECOMMENDATION ENGINE
                    // =================================================

                    System.out.println(
                            "\n================================="
                    );

                    System.out.println(
                            "   WEEK 12 - RECOMMENDATION ENGINE"
                    );

                    System.out.println(
                            "================================="
                    );

                    // ---------------------------------------------
                    // PURCHASE HISTORY
                    // ---------------------------------------------

                    List<Product> purchaseHistory =
                            new ArrayList<>();

                    purchaseHistory.add(
                            new Product(
                                    "P001",
                                    "Milk",
                                    50.0,
                                    500.0,
                                    20,
                                    "8880003770108"
                            )
                    );

                    // ---------------------------------------------
                    // CURRENT SHOPPING BASKET
                    // ---------------------------------------------

                    List<Product> shoppingBasket =
                            new ArrayList<>();

                    for (CartItem item : cart.getItems()) {

                        Product product =
                                item.getProduct();

                        if (product != null) {

                            shoppingBasket.add(product);
                        }
                    }

                    // ---------------------------------------------
                    // AVAILABLE PRODUCTS
                    // ---------------------------------------------

                    Product[] availableProducts = {

                            new Product(
                                    "P001",
                                    "Milk",
                                    50.0,
                                    500.0,
                                    20,
                                    "8880003770108"
                            ),

                            new Product(
                                    "P002",
                                    "Bread",
                                    40.0,
                                    400.0,
                                    15,
                                    "923123424327"
                            ),

                            new Product(
                                    "P003",
                                    "Soap",
                                    35.0,
                                    100.0,
                                    30,
                                    "123456789012345"
                            )
                    };

                    // ---------------------------------------------
                    // CUSTOMER INFORMATION
                    // ---------------------------------------------

                    String customerLocation =
                            currentCustomer.getAddress();

                    String customerType =
                            "Family";

                    String season =
                            "Winter";

                    System.out.println(
                            "\nCUSTOMER INFORMATION"
                    );

                    System.out.println(
                            "Location: " +
                                    customerLocation
                    );

                    System.out.println(
                            "Customer Type: " +
                                    customerType
                    );

                    System.out.println(
                            "Season: " +
                                    season
                    );

                    // ---------------------------------------------
                    // RECOMMENDATION ENGINE
                    // ---------------------------------------------

                    RecommendationEngine recommendationEngine =
                            new RecommendationEngine(
                                    customerLocation,
                                    customerType,
                                    season
                            );

                    // ---------------------------------------------
                    // GENERATE RECOMMENDATIONS
                    // ---------------------------------------------

                    List<Product> recommendations =
                            recommendationEngine.generateRecommendations(
                                    purchaseHistory,
                                    shoppingBasket,
                                    availableProducts
                            );

                    // ---------------------------------------------
                    // DISPLAY RECOMMENDATIONS
                    // ---------------------------------------------

                    recommendationEngine.displayRecommendations(
                            recommendations
                    );

                    System.out.println(
                            "Total Recommendations: " +
                                    recommendations.size()
                    );

                    System.out.println(
                            "================================="
                    );

                    if (purchaseId != -1) {

                        System.out.println(
                                "Purchase saved successfully."
                        );

                        System.out.println(
                                "Purchase ID: "
                                        + purchaseId
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Purchase history could not be saved.",
                                "Purchase History Error",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }


                    if (pdfPath != null) {

                        JOptionPane.showMessageDialog(
                                this,
                                "E-Bill PDF created successfully!\n\n"
                                        + "Saved at:\n"
                                        + pdfPath,
                                "E-Bill Created",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Payment was successful, "
                                        + "but the PDF could not be created.",
                                "PDF Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }


                    // =================================================
                    // DISPLAY DIGITAL E-BILL
                    // =================================================

                    String eBill =
                            Checkout.createBill(
                                    cart,
                                    selectedMethod
                            );


                    JTextArea billArea =
                            new JTextArea(
                                    eBill
                            );


                    billArea.setFont(
                            new Font(
                                    "Monospaced",
                                    Font.PLAIN,
                                    14
                            )
                    );


                    billArea.setEditable(
                            false
                    );


                    JScrollPane scrollPane =
                            new JScrollPane(
                                    billArea
                            );


                    scrollPane.setPreferredSize(
                            new Dimension(
                                    500,
                                    450
                            )
                    );


                    JOptionPane.showMessageDialog(
                            this,
                            scrollPane,
                            "Digital E-Bill",
                            JOptionPane.INFORMATION_MESSAGE
                    );


                    // =================================================
                    // RESET
                    // =================================================

                    resetTrolley();
                }
        );


        paymentDialog.add(
                panel
        );


        paymentDialog.setVisible(
                true
        );
    }


    // =========================================================
    // RESET TROLLEY
    // =========================================================

    private void resetTrolley() {

        cart.clearCart();


        currentProduct =
                null;


        cartArea.setText(
                "No items yet."
        );


        totalLabel.setText(
                "TOTAL: ₹0.00"
        );


        barcodeField.setText(
                ""
        );


        actualWeightField.setText(
                ""
        );


        productName.setText(
                "Product: -"
        );


        productPrice.setText(
                "Price: -"
        );


        productWeight.setText(
                "Expected Weight: -"
        );


        verificationStatus.setText(
                "Status: Ready for next customer"
        );


        verificationStatus.setForeground(
                SUCCESS
        );


        addToCartButton.setEnabled(
                false
        );
    }


    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                () -> {

                    TrolleyGUI window =
                            new TrolleyGUI();

                    window.setVisible(
                            true
                    );
                }
        );
    }
}