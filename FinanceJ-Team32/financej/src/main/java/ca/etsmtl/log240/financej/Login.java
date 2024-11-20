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
        userText.setName("username");

        // Password label and password field
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField(20);
        passText.setName("password");
        passText.setEchoChar('*'); // Sets the password field to blur the text

        // Add components to the panel
        panel.add(userLabel);
        panel.add(userText);
        panel.add(passLabel);
        panel.add(passText);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setName("login");
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());

                boolean b = false;

                b=authenticate(frame, "admin.TXT", username, password);
                b=authenticate(frame, "usersPlus.TXT", username, password);
                b=authenticate(frame, "usersNormal.TXT", username, password);

                if(!b){
                    JOptionPane.showMessageDialog(frame, "Invalid username or password.");
                }
            }
        });

        // Add the panel and button to the frame
        frame.add(panel, BorderLayout.CENTER);
        frame.add(loginButton, BorderLayout.SOUTH);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }

    public boolean authenticate(JFrame frame, String filename, String username,
                             String password){

        boolean b = false;
        try {
            FileReader fr = new FileReader(filename);
            Scanner scanner = new Scanner(fr);
            scanner.useDelimiter(", | \n");



            while (scanner.hasNext()) {
                String un = scanner.next();
                String pass = scanner.next();

                //System.out.println("scanned username:"+un);
                //System.out.println("scanned password:"+pass);

                if (username.equals(un.trim()) && password.equals(
                        pass.trim())) {
                    JOptionPane.showMessageDialog(frame, "Login successful!");
                    financeJ = new FinanceJ(filename);
                    financeJ.setVisible(true);
                    scanner.close();
                    b = true;
                    frame.dispose();
                }
            }

        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(frame, "An error occured.");
            throw new RuntimeException(ex);
        }
        return b;
    }







    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Login().initLogin());
    }
}

