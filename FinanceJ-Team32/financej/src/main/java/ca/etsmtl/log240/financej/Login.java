package ca.etsmtl.log240.financej;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends javax.swing.JFrame {

    private FinanceJ financeJ;

    private void initComponents() {
        financeJ = new FinanceJ();
        financeJ.setVisible(false);
    }

    public void initLogin(){
        JFrame frame = new JFrame("Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new BorderLayout());

        // Create a panel for the input fields and labels
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 5, 5));
        panel.setBorder(new EmptyBorder(20, 10, 10, 10));

        // Username label and text field
        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField(20);

        // Password label and password field
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField(20);
        passText.setEchoChar('*'); // Sets the password field to blur the text

        // Add components to the panel
        panel.add(userLabel);
        panel.add(userText);
        panel.add(passLabel);
        panel.add(passText);

        initComponents();

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());

                // You can add authentication logic here
                if ("admin".equals(username) && "admin".equals(password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful!");
                    financeJ.setVisible(true);
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password.");
                }
            }
        });

        // Add the panel and button to the frame
        frame.add(panel, BorderLayout.CENTER);
        frame.add(loginButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().initLogin();
            }
        });
    }
}

