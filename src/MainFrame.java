import java.awt.Button;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainFrame extends Frame
        implements ActionListener {

    private MenuBar menuBar;

    private Menu customerMenu;
    private Menu productMenu;
    private Menu purchaseMenu;
    private Menu systemMenu;

    private MenuItem customerItem;
    private MenuItem productItem;
    private MenuItem purchaseItem;
    private MenuItem aboutItem;
    private MenuItem exitItem;

    private Button customerButton;
    private Button productButton;
    private Button purchaseButton;

    public MainFrame() {

        setTitle("Smart Retail System - Main Menu");

        setSize(600, 400);

        setLayout(
                new GridLayout(5, 1, 10, 10)
        );

        // =====================================
        // MENU BAR
        // =====================================

        menuBar = new MenuBar();

        // Customer Menu
        customerMenu = new Menu("Customer");

        customerItem =
                new MenuItem("Customer Registration");

        customerItem.addActionListener(this);

        customerMenu.add(customerItem);

        // Product Menu
        productMenu = new Menu("Product");

        productItem =
                new MenuItem("Product Registration");

        productItem.addActionListener(this);

        productMenu.add(productItem);

        // Purchase Menu
        purchaseMenu = new Menu("Purchase");

        purchaseItem =
                new MenuItem("New Purchase");

        purchaseItem.addActionListener(this);

        purchaseMenu.add(purchaseItem);

        // System Menu
        systemMenu = new Menu("System");

        aboutItem =
                new MenuItem("About");

        aboutItem.addActionListener(this);

        exitItem =
                new MenuItem("Exit");

        exitItem.addActionListener(this);

        systemMenu.add(aboutItem);

        systemMenu.addSeparator();

        systemMenu.add(exitItem);

        // Add menus to menu bar
        menuBar.add(customerMenu);
        menuBar.add(productMenu);
        menuBar.add(purchaseMenu);
        menuBar.add(systemMenu);

        setMenuBar(menuBar);

        // =====================================
        // MAIN SCREEN
        // =====================================

        Label title =
                new Label(
                        "SMART RETAIL SYSTEM",
                        Label.CENTER
                );

        add(title);

        add(
                new Label(
                        "Java AWT Retail Management System",
                        Label.CENTER
                )
        );

        // Customer Button
        customerButton =
                new Button(
                        "Customer Registration"
                );

        customerButton.addActionListener(this);

        add(customerButton);

        // Product Button
        productButton =
                new Button(
                        "Product Registration"
                );

        productButton.addActionListener(this);

        add(productButton);

        // Purchase Button
        purchaseButton =
                new Button(
                        "New Purchase"
                );

        purchaseButton.addActionListener(this);

        add(purchaseButton);

        // =====================================
        // WINDOW CLOSING
        // =====================================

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

        // =====================================
        // CUSTOMER
        // =====================================

        if (e.getSource() == customerItem ||
                e.getSource() == customerButton) {

            new CustomerFrame();
        }

        // =====================================
        // PRODUCT
        // =====================================

        else if (
                e.getSource() == productItem ||
                        e.getSource() == productButton) {

            new ProductFrame();
        }

        // =====================================
        // PURCHASE
        // =====================================

        else if (
                e.getSource() == purchaseItem ||
                        e.getSource() == purchaseButton) {

            new PurchaseFrame();
        }

        // =====================================
        // ABOUT
        // =====================================

        else if (e.getSource() == aboutItem) {

            showDialog(
                    "About Smart Retail System",
                    "Smart Retail System\n"
                            + "Java AWT Module - Week 11"
            );
        }

        // =====================================
        // EXIT
        // =====================================

        else if (e.getSource() == exitItem) {

            dispose();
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

        new MainFrame();
    }
}