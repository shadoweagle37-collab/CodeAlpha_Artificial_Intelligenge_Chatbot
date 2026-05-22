import java.awt.*;
import java.awt.event.*;
import java.time.LocalTime;
import javax.swing.*;

public class IntelliChatGUI extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendButton;

    IntelliChatGUI() {

        setTitle("IntelliChat AI Assistant");
        setSize(500, 600);
        setLayout(new BorderLayout());

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());

        messageField = new JTextField();
        sendButton = new JButton("Send");

        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> actionPerformed(e));

        chatArea.append("Bot : Hello! I am IntelliChat.\n");
        chatArea.append("Bot : Ask me anything.\n\n");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userMessage = messageField.getText();

        chatArea.append("You : " + userMessage + "\n");

        String lowerMessage = userMessage.toLowerCase();

        // Bot Responses
        if (lowerMessage.contains("hello") ||
            lowerMessage.contains("hi")) {

            chatArea.append(
                "Bot : Hello! Nice to meet you.\n\n");
        }

        else if (lowerMessage.contains("java")) {

            chatArea.append(
                "Bot : Java is a popular programming language.\n\n");
        }

        else if (lowerMessage.contains("time")) {

            chatArea.append(
                "Bot : Current Time is " +
                LocalTime.now() + "\n\n");
        }

        else if (lowerMessage.contains("ai")) {

            chatArea.append(
                "Bot : Artificial Intelligence helps machines think smartly.\n\n");
        }

        else if (lowerMessage.contains("bye")) {

            chatArea.append(
                "Bot : Goodbye! Have a great day.\n\n");
        }

        else {

            chatArea.append(
                "Bot : Sorry, I don't understand that.\n\n");
        }

        messageField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(IntelliChatGUI::new);
    }
}