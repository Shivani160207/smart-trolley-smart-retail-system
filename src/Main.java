import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrolleyGUI gui = new TrolleyGUI();
            gui.setVisible(true);
        });
    }
}
