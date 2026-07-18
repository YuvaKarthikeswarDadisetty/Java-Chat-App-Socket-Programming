package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * -------------------------------------------------------
 * Chat App with Socket Programming
 *
 * UserPanel.java
 *
 * Phase 9.5
 *
 * Features
 * --------
 * ✓ Online Users List
 * ✓ Scrollable
 * ✓ Dynamic Updates
 * ✓ Professional UI
 * -------------------------------------------------------
 */
public class UserPanel extends JPanel {

    /**
     * User list model.
     */
    private final DefaultListModel<String> userModel;

    /**
     * User list.
     */
    private final JList<String> userList;

    /**
     * Constructor.
     */
    public UserPanel() {

        setLayout(new BorderLayout());

        setPreferredSize(new Dimension(180, 0));

        JLabel title =
                new JLabel(
                        "Online Users",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15));

        add(title, BorderLayout.NORTH);

        userModel =
                new DefaultListModel<>();

        userList =
                new JList<>(userModel);

        userList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        userList.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14));

        JScrollPane scrollPane =
                new JScrollPane(userList);

        add(scrollPane, BorderLayout.CENTER);

    }

    /**
     * Adds a user.
     */
    public void addUser(String username) {

        if (!userModel.contains(username)) {

            userModel.addElement(username);

        }

    }

    /**
     * Removes a user.
     */
    public void removeUser(String username) {

        userModel.removeElement(username);

    }

    /**
     * Clears users.
     */
    public void clearUsers() {

        userModel.clear();

    }

    /**
     * Replaces all users.
     */
    public void setUsers(List<String> users) {

        userModel.clear();

        for (String user : users) {

            userModel.addElement(user);

        }

    }

    /**
     * Returns selected user.
     */
    public String getSelectedUser() {

        return userList.getSelectedValue();

    }

    /**
     * Returns JList.
     */
    public JList<String> getUserList() {

        return userList;

    }

}