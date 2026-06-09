package bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1 ,   label2  , label3 ;
    JTextField text1 ;
    JPasswordField pass1 ;
    JButton button1 ,button2 ,button3  ;


    Login() {
        super("Bank Management System");

        setLayout(null);
        getContentPane().setBackground(new Color(240, 244, 248));

        // Logo
        ImageIcon logoIcon = new ImageIcon(
                ClassLoader.getSystemResource("icons/bank.png"));
        Image logoImg = logoIcon.getImage()
                .getScaledInstance(90, 90, Image.SCALE_SMOOTH);

        JLabel logo = new JLabel(new ImageIcon(logoImg));
        logo.setBounds(355, 20, 90, 90);
        add(logo);

        // Heading
        JLabel heading = new JLabel("Welcome to Secure Bank");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(new Color(33, 37, 41));
        heading.setBounds(240, 110, 400, 40);
        add(heading);

        JLabel subHeading = new JLabel("Internet Banking Login");
        subHeading.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subHeading.setForeground(Color.GRAY);
        subHeading.setBounds(320, 145, 220, 25);
        add(subHeading);

        // Login Card
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(180, 190, 500, 220);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(220, 220, 220), 1));
        add(panel);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        // Card Number
        label2 = new JLabel("Card Number");
        label2.setFont(labelFont);
        label2.setBounds(40, 40, 130, 30);
        panel.add(label2);

        text1 = new JTextField();
        text1.setFont(fieldFont);
        text1.setBounds(180, 40, 260, 35);
        panel.add(text1);

        // PIN
        label3 = new JLabel("PIN");
        label3.setFont(labelFont);
        label3.setBounds(40, 95, 130, 30);
        panel.add(label3);

        pass1 = new JPasswordField();
        pass1.setFont(fieldFont);
        pass1.setBounds(180, 95, 260, 35);
        panel.add(pass1);

        // Sign In Button
        button1 = new JButton("Sign In");
        button1.setBounds(40, 160, 120, 40);
        button1.setBackground(new Color(0, 123, 255));
        button1.setForeground(Color.WHITE);
        button1.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button1.setFocusPainted(false);
        button1.setBorderPainted(false);
        button1.addActionListener(this);
        panel.add(button1);

        // Clear Button
        button2 = new JButton("Clear");
        button2.setBounds(180, 160, 120, 40);
        button2.setBackground(new Color(108, 117, 125));
        button2.setForeground(Color.WHITE);
        button2.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button2.setFocusPainted(false);
        button2.setBorderPainted(false);
        button2.addActionListener(this);
        panel.add(button2);

        // Sign Up Button
        button3 = new JButton("Create Account");
        button3.setBounds(320, 160, 160, 40);
        button3.setBackground(new Color(40, 167, 69));
        button3.setForeground(Color.WHITE);
        button3.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button3.setFocusPainted(false);
        button3.setBorderPainted(false);
        button3.addActionListener(this);
        panel.add(button3);

        // Footer
        JLabel footer = new JLabel(
                "Secure Banking System © 2026");
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setBounds(330, 430, 220, 20);
        add(footer);

        setSize(850, 520);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if(e.getSource() == button1 ){

                Conn c= new Conn();
                String cardNumber = text1.getText();
                String pin = pass1.getText();
                String q = "select * from login where card_number = '"+cardNumber+"' and pin = '"+pin+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if(resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }else{
                    JOptionPane.showMessageDialog(null , "Incorrect Card Number or PIN");
                }
                
            } else if (e.getSource() == button2) {
                text1.setText("");
                pass1.setText("");
                
            } else if (e.getSource()== button3) {
                new Signup();
                setVisible(false);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            throw new RuntimeException(ex);
        }
    }
}
