//Zaid AlTork 20229502012
//Anas Abdallah 20229502084

import javax.swing.*;
import java.util.HashMap;


public class LoginSystem3 {
    // Store username and password (for now, just in memory)
    static HashMap<String, String> users = new HashMap<>();

    public static void main(String[] args) {
        // Create the login window
        JFrame frame = new JFrame("Login System");
        frame.setSize(300, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Username label and field
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 80, 25);
        frame.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(100, 20, 160, 25);
        frame.add(userField);

        // Password label and field
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 60, 80, 25);
        frame.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(100, 60, 160, 25);
        frame.add(passField);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 100, 80, 25);
        frame.add(loginButton);

        // Register button
        JButton registerButton = new JButton("Register");
        registerButton.setBounds(100, 130, 100, 25);
        frame.add(registerButton);

        // Message label
        JLabel messageLabel = new JLabel("");
        messageLabel.setBounds(20, 170, 250, 25);
        frame.add(messageLabel);

        // Preload one account
        users.put("admin", "Admin@123");

        // Login button action
        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (users.containsKey(username) && users.get(username).equals(password)) {
                messageLabel.setText("Login successful!");
            } else {
                messageLabel.setText("Invalid username or password.");
            }
        });

        // Register button action
        registerButton.addActionListener(e -> openRegisterWindow());

        frame.setVisible(true);
    }

    // Function to open the register window
    public static void openRegisterWindow() {
        JFrame regFrame = new JFrame("Register");
        regFrame.setSize(300, 250);
        regFrame.setLayout(null);

        JLabel newUserLabel = new JLabel("New Username:");
        newUserLabel.setBounds(20, 20, 100, 25);
        regFrame.add(newUserLabel);

        JTextField newUserField = new JTextField();
        newUserField.setBounds(130, 20, 130, 25);
        regFrame.add(newUserField);

        JLabel newPassLabel = new JLabel("New Password:");
        newPassLabel.setBounds(20, 60, 100, 25);
        regFrame.add(newPassLabel);

        JPasswordField newPassField = new JPasswordField();
        newPassField.setBounds(130, 60, 130, 25);
        regFrame.add(newPassField);

        JButton createButton = new JButton("Create");
        createButton.setBounds(90, 100, 100, 25);
        regFrame.add(createButton);

        JLabel regMessage = new JLabel("");
        regMessage.setBounds(20, 140, 250, 25);
        regFrame.add(regMessage);

        // Create account action
        createButton.addActionListener(e -> {
            String newUsername = newUserField.getText();
            String newPassword = new String(newPassField.getPassword());

            if (users.containsKey(newUsername)) {
                regMessage.setText("Username already exists.");
            } else if (!isStrongPassword(newPassword)) {
                regMessage.setText("<html>Password too weak!<br>Use A-Z, a-z, 0-9, and special char.</html>");
            } else {
                users.put(newUsername, newPassword);
                regMessage.setText("Account created!");
            }
        });

        regFrame.setVisible(true);
    }

    // Password strength checker function
  public static boolean isStrongPassword(String password) {
    boolean hasLower = false;
    boolean hasUpper = false;
    boolean hasDigit = false;
    boolean hasSpecial = false;
    boolean isLongEnough = password.length() >= 8;

    for (int i = 0; i < password.length(); i++) {
        char c = password.charAt(i);
        if (Character.isLowerCase(c)) {
            hasLower = true;
        } else if (Character.isUpperCase(c)) {
            hasUpper = true;
        } else if (Character.isDigit(c)) {
            hasDigit = true;
        } else {
            hasSpecial = true; // Not a letter or number → special character
        }
    }

    return hasLower && hasUpper && hasDigit && hasSpecial && isLongEnough;
}

}

/*Brute Force protection
 * 
 * Introduce variable boolean isFirstTimeLogIn;
 * check when the user logs in if its the first time and if its true then don't log them in even if its the correct password
 * brute forcing would not work because a person would think they might of made a mistake and try to type the password again but a machine would skip the correct password without ever knowing :) 
 */