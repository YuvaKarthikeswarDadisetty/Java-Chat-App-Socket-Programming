package gui;

import javax.swing.*;
import java.awt.*;

public class ChatFrame extends JFrame {

    private final JTextArea chatArea;
    private final JTextField messageField;
    private final JButton sendButton;

    private final DefaultListModel<String> userListModel;
    private final JList<String> onlineUsersList;

    private final JLabel statusLabel;

    private final ChatClientGUI controller;

    public ChatFrame(ChatClientGUI controller, String username) {

        this.controller = controller;

        setTitle("Java Socket Chat | Connected as " + username);
        setSize(1100, 700);
        setMinimumSize(new Dimension(900,600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ((JComponent)getContentPane())
        .setBorder(
                BorderFactory.createEmptyBorder(
                        8,8,8,8));

        setLayout(new BorderLayout(10, 10));

        //-------------------------------------------------
        // Header
        //-------------------------------------------------

        JLabel header =
                new JLabel(
                        "Java Socket Chat",
                        SwingConstants.CENTER);

        header.setOpaque(true);

        header.setBackground(new Color(41,128,185));

        header.setForeground(Color.WHITE);

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        10,0,10,0));

        header.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24));

        add(header, BorderLayout.NORTH);

        //-------------------------------------------------
        // Chat Area
        //-------------------------------------------------

        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setFont(
                new Font("Segoe UI", Font.PLAIN, 15));
        
        chatArea.setBackground(
                new Color(250,250,250));

        chatArea.setForeground(Color.BLACK);

        chatArea.setCaretColor(Color.BLACK);
        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        JScrollPane chatScrollPane =
                new JScrollPane(chatArea);

        //-------------------------------------------------
        // Online Users
        //-------------------------------------------------

        userListModel =
                new DefaultListModel<>();

        onlineUsersList =
                new JList<>(userListModel);

        onlineUsersList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JScrollPane userScrollPane =
                new JScrollPane(onlineUsersList);

        userScrollPane.setPreferredSize(
                new Dimension(220, 0));

        JPanel usersPanel =
                new JPanel(new BorderLayout());

        usersPanel.add(
                new JLabel(
                        "Online Users",
                        SwingConstants.CENTER),
                BorderLayout.NORTH);

        usersPanel.add(
                userScrollPane,
                BorderLayout.CENTER);

        //-------------------------------------------------
        // Split Pane
        //-------------------------------------------------

        JSplitPane splitPane =
                new JSplitPane(
                        JSplitPane.HORIZONTAL_SPLIT,
                        chatScrollPane,
                        usersPanel);

        splitPane.setResizeWeight(0.80);

        add(splitPane,
                BorderLayout.CENTER);

        //-------------------------------------------------
        // Bottom Panel
        //-------------------------------------------------

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        messageField = new JTextField();

        sendButton = new JButton("Send");

        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        //-------------------------------------------------
        // Status Bar
        //-------------------------------------------------

        statusLabel = new JLabel("🟢 Connected");

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10));

        //-------------------------------------------------
        // South Panel
        //-------------------------------------------------

        JPanel southPanel = new JPanel(new BorderLayout());

        southPanel.add(bottomPanel, BorderLayout.CENTER);
        southPanel.add(statusLabel, BorderLayout.SOUTH);

        add(southPanel, BorderLayout.SOUTH);

        //-------------------------------------------------
        // Event Listeners
        //-------------------------------------------------

        sendButton.addActionListener(
                e -> sendMessage());

        messageField.addActionListener(
                e -> sendMessage());

    }

    /**
     * Send button handler.
     */
    private void sendMessage() {

        String message =
                messageField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        controller.sendMessage(message);

        messageField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15));

        messageField.setMargin(
                new Insets(
                        8,8,8,8));

        messageField.setText("");

        messageField.requestFocus();

    }

    /**
     * Append message to chat window.
     */
    public void appendMessage(String message) {

        SwingUtilities.invokeLater(() -> {

            chatArea.append(message + "\n");

            chatArea.setCaretPosition(
                    chatArea.getDocument().getLength());

        });

    }

    /**
     * Replace online users list.
     */
    public void updateOnlineUsers(
            java.util.List<String> users) {

        SwingUtilities.invokeLater(() -> {

            userListModel.clear();

            for (String user : users) {

                userListModel.addElement(user);

            }

        });

    }

    /**
     * Update connection status.
     */
    public void setStatus(String status) {

        SwingUtilities.invokeLater(() ->
                statusLabel.setText(status));

    }

}