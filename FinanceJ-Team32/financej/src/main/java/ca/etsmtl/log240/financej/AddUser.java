package ca.etsmtl.log240.financej;



import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.io.*;


public class AddUser extends javax.swing.JFrame {

    private static AddUser instance = new AddUser();

    private AddUser() {
        initComponents();
    }

    public static AddUser getInstance() {
        return instance;
    }

    public void initComponents() {
        JFrame frame = new JFrame("Add User");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new BorderLayout());

        // Create a panel for the input fields and labels
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 5, 5));
        panel.setBorder(new EmptyBorder(20, 10, 10, 20));

        JLabel title = new JLabel("Add User");
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        JLabel placeholder = new JLabel("");
        // Username label and text field
        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField(20);

        // Password label and password field
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField(20);
        passText.setEchoChar('*'); // Sets the password field to blur the text

        // Checkboxes to decide the type of user to be added

        JCheckBox checkbox1 = new JCheckBox("Privilieged user");
        JCheckBox checkbox2 = new JCheckBox("Normal user");



        // Add an ItemListener to each checkbox to handle exclusivity
        checkbox1.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (checkbox1.isSelected()) {
                    checkbox2.setSelected(false); // Deselect checkbox2 when checkbox1 is selected
                }
            }
        });

        checkbox1.setSelected(true);

        checkbox2.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (checkbox2.isSelected()) {
                    checkbox1.setSelected(false); // Deselect checkbox1 when checkbox2 is selected
                }
            }
        });

        // Add components to the panel
        panel.add(title);
        panel.add(placeholder);
        panel.add(userLabel);
        panel.add(userText);
        panel.add(passLabel);
        panel.add(passText);
        panel.add(checkbox1);
        panel.add(checkbox2);


        // Register button
        JButton registerButton = new JButton("Add User");
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());

                String filename = ".TXT";

                if (checkbox1.isSelected()) {
                    filename = "usersPlus"+filename;
                } else if (checkbox2.isSelected()) {
                    filename = "usersNormal"+filename;
                }

                register(frame, filename, username, password);

            }
        });

        JButton close = new JButton("Close");
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                instance.dispose();
            }
        });

        // Add the panel and button to the frame
        frame.add(panel, BorderLayout.CENTER);
        frame.add(registerButton, BorderLayout.SOUTH);
        //frame.add(close, BorderLayout.EAST);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void register(JFrame frame, String filename, String username,
                             String password){
        try{

            FileWriter fw = new FileWriter(filename, true);
            fw.write(""+username+","+password);
            fw.write(System.lineSeparator());
            fw.close();
            JOptionPane.showMessageDialog(frame, "User registration " +
                    "successful!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "User registration " +
                    "unsuccessful!");
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> getInstance());
    }
}

