import javax.swing.*;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ChatBotGUI extends JFrame {
    
    private JTextPane chatPane;
    private JTextField inputField;
    private JButton sendButton;
    private ChatBotEngine engine;
    private HTMLEditorKit kit;
    private HTMLDocument doc;

    public ChatBotGUI() {
        engine = new ChatBotEngine();
        
        setTitle("Interactive AI Chatbot");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Setup JTextPane with HTML support
        chatPane = new JTextPane();
        chatPane.setEditable(false);
        chatPane.setBackground(new Color(230, 235, 240));
        kit = new HTMLEditorKit();
        doc = new HTMLDocument();
        chatPane.setEditorKit(kit);
        chatPane.setDocument(doc);
        
        // Add basic CSS styles
        kit.getStyleSheet().addRule("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; font-size: 14px; margin: 10px; }");
        kit.getStyleSheet().addRule(".chat-container { width: 100%; margin-bottom: 15px; clear: both; }");
        kit.getStyleSheet().addRule(".user-msg { background-color: #0078D7; color: white; padding: 10px 15px; border-radius: 15px 15px 0px 15px; margin-left: 50px; float: right; display: inline-block; }");
        kit.getStyleSheet().addRule(".bot-msg { background-color: #FFFFFF; color: #333333; padding: 10px 15px; border-radius: 15px 15px 15px 0px; margin-right: 50px; float: left; border: 1px solid #DDDDDD; display: inline-block; }");
        kit.getStyleSheet().addRule(".clear { clear: both; }");
        
        JScrollPane scrollPane = new JScrollPane(chatPane);
        scrollPane.setBorder(null);

        // Input Panel
        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setBackground(new Color(0, 120, 215));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout(10, 0));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        inputPanel.setBackground(Color.WHITE);
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        // Action Listeners
        ActionListener sendAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processInput();
            }
        };

        sendButton.addActionListener(sendAction);
        
        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    processInput();
                }
            }
        });

        // Initialize Chat HTML
        try {
            kit.insertHTML(doc, doc.getLength(), "<html><body><div id='content'></div></body></html>", 0, 0, null);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initial greeting
        appendMessage("bot", engine.getInitialGreeting());
    }

    private void processInput() {
        String userInput = inputField.getText().trim();
        if (!userInput.isEmpty()) {
            appendMessage("user", userInput);
            inputField.setText("");
            
            Timer timer = new Timer(600, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String response = engine.getResponse(userInput);
                    appendMessage("bot", response);
                }
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void appendMessage(String type, String message) {
        try {
            String cssClass = type.equals("user") ? "user-msg" : "bot-msg";
            String align = type.equals("user") ? "right" : "left";
            
            // Escape simple HTML
            message = message.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");

            String html = "<div class='chat-container' style='text-align: " + align + ";'>"
                        + "<div class='" + cssClass + "'>" + message + "</div>"
                        + "</div><div class='clear'></div>";
            
            kit.insertHTML(doc, doc.getLength(), html, 0, 0, null);
            chatPane.setCaretPosition(doc.getLength());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
