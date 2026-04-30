import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        // Set cross-platform Java L&F (also called "Metal")
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Could not set system look and feel. Falling back to default.");
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                ChatBotGUI gui = new ChatBotGUI();
                gui.setVisible(true);
            }
        });
    }
}
