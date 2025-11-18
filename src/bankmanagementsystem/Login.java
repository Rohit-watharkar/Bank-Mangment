package bankmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {
    JLabel lebel1, lavel2, label3;

    JTextField jTextField2;
    JPasswordField passwordField3;

    JButton button1, button2, button3;

    Login() {
        super("Bank Management System");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 10, 100, 100);
        add(image);

        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(520, 350, 100, 100);
        add(iimage);

        lebel1 = new JLabel("WELCOME TO ATM");
        lebel1.setForeground(Color.WHITE);
        lebel1.setFont(new Font("AvantGarde", Font.BOLD, 38));
        lebel1.setBounds(230, 125, 450, 40);
        add(lebel1);

        lavel2 = new JLabel("Card NO:");
        lavel2.setFont(new Font("Raleway", Font.BOLD, 28));
        lavel2.setForeground(Color.WHITE);
        lavel2.setBounds(100, 200, 200, 30);
        add(lavel2);

        // ✅ Use class variable instead of local variable
        jTextField2 = new JTextField(15);
        jTextField2.setBounds(325, 190, 230, 30);
        jTextField2.setFont(new Font("Arial", Font.BOLD, 14));
        add(jTextField2);

        label3 = new JLabel("PIN:");
        label3.setFont(new Font("Raleway", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(100, 250, 375, 30);
        add(label3);

        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(325, 250, 230, 30);
        passwordField3.setFont(new Font("Arial", Font.BOLD, 14));
        add(passwordField3);

        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial", Font.PLAIN, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(300, 300, 100, 30);
        button1.addActionListener(this);
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.PLAIN, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(430, 300, 100, 30);
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.PLAIN, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        add(button3);

        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0, 0, 850, 480);
        add(iiimage);

        setLayout(null);
        setSize(850, 480);
        setLocation(150, 150);
        setVisible(true);
        // setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == button1) {
                String cardNo = jTextField2.getText();
                String pin = String.valueOf(passwordField3.getPassword());

                if (cardNo.equals("12345678") && pin.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    // Open next screen here
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Card No or PIN", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } else if (e.getSource() == button2) {
                jTextField2.setText("");
                passwordField3.setText("");  // ✅ Correct method to clear password field

            } else if (e.getSource() == button3) {
                JOptionPane.showMessageDialog(null, "Redirecting to Registration Page...");
                // Open sign-up screen here
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
