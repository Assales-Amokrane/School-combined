package ca.etsmtl.log240.financej;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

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

                authenticate(frame, "admin.TXT", username, password);
                authenticate(frame, "users.TXT", username, password);
            }
        });

        // Add the panel and button to the frame
        frame.add(panel, BorderLayout.CENTER);
        frame.add(loginButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    public void authenticate(JFrame frame, String filename, String username,
                             String password){
        try {
            FileReader fr = new FileReader(filename);
            Scanner scanner = new Scanner(fr);
            scanner.useDelimiter(",");

            boolean b = false;

            System.out.println(username);
            System.out.println(password);

            while (scanner.hasNext()) {
                String un = scanner.next();
                String pass = scanner.next();
                System.out.println(un);
                System.out.println(pass);

                if (username.trim().equals(un.trim().replaceAll("\n", ""
                )) && password.trim().equals(
                        pass.trim().replaceAll("\n", ""))) {
                    JOptionPane.showMessageDialog(frame, "Login successful!");
                    financeJ.setVisible(true);
                    scanner.close();
                    b = true;
                    frame.dispose();
                }
            }
            if(!b){
                JOptionPane.showMessageDialog(frame, "Invalid username or password.");
            }

        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        }
    }







    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Login().initLogin());
    }
}

