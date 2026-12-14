import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CreateAccountPanel extends JFrame {
    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmField;
    private JPanel jPanel;
    private JButton createButton, cancelButton;

    public CreateAccountPanel() {
        jPanel = new JPanel(new GridLayout(0, 2, 8, 8));
        jPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        nameField = new JTextField(15);
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);
        confirmField = new JPasswordField(15);
        createButton = new JButton("Create");
        cancelButton = new JButton("Cancel");

        initializeCreate();
    }

    public void initializeCreate() {
        jPanel.add(new JLabel("Name:"));
        jPanel.add(nameField);
        jPanel.add(new JLabel("Username:"));
        jPanel.add(usernameField);
        jPanel.add(new JLabel("Password:"));
        jPanel.add(passwordField);
        jPanel.add(new JLabel("Confirm password:"));
        jPanel.add(confirmField);
        jPanel.add(cancelButton);
        jPanel.add(createButton);

        add(jPanel);
        setTitle("Create Account");
        // only close THIS window, not the whole program
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public String getFullName() {
        return nameField.getText();
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public String getConfirmPassword() {
        return new String(confirmField.getPassword());
    }

    public void addActionListenerCreate(ActionListener listener) {
        createButton.addActionListener(listener);
    }

    public void addActionListenerCancel(ActionListener listener) {
        cancelButton.addActionListener(listener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}