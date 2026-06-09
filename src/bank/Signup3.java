//package bank;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class Signup3 extends JFrame {
//    JRadioButton r1 , r2 , r3 , r4;
//    JCheckBox c1, c2, c3, c4 , c5 , c6;
//    JButton s , c;
//
//    Signup3(){
//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
//        Image i2 = i1.getImage().getScaledInstance(100 ,100, Image.SCALE_DEFAULT);
//        ImageIcon i3 = new ImageIcon(i2);
//        JLabel image = new JLabel(i3);
//        image.setBounds(150 , 5 , 100 , 100);
//        add(image);
//
//        JLabel l1 = new JLabel("Page 3");
//        l1.setFont(new Font("Raleway" , Font.BOLD , 22));
//        l1.setBounds(280 , 40 , 400 , 40);
//        add(l1);
//        JLabel l2 = new JLabel("Account Details");
//        l2.setFont(new Font("Raleway" , Font.BOLD , 22));
//        l2.setBounds(280 , 70 , 400 , 40);
//        add(l2);
//
//        JLabel l3 = new JLabel("Account Type: ");
//        l3.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l3.setBounds(100 , 140 , 200 , 30);
//        add(l3);
//        r1 = new JRadioButton("Saving Account");
//        r1.setFont(new Font("Raleway" , Font.BOLD , 16));
//        r1.setBackground(new Color(215 , 252, 252));
//        r1.setBounds(100 , 180 , 150 , 30);
//        add(r1);
//        r2 = new JRadioButton("Fixed Deposit Account");
//        r2.setFont(new Font("Raleway" , Font.BOLD , 16));
//        r2.setBackground(new Color(215 , 252, 252));
//        r2.setBounds(350 , 180 , 300 , 30);
//        add(r2);
//        r3 = new JRadioButton("Current Account");
//        r3.setFont(new Font("Raleway" , Font.BOLD , 16));
//        r3.setBackground(new Color(215 , 252, 252));
//        r3.setBounds(100 , 220 , 250 , 30);
//        add(r3);
//        r4 = new JRadioButton("Recurring Deposit Account");
//        r4.setFont(new Font("Raleway" , Font.BOLD , 16));
//        r4.setBackground(new Color(215 , 252, 252));
//        r4.setBounds(350 , 220 , 250 , 30);
//        add(r4);
//        ButtonGroup bg= new ButtonGroup();
//        bg.add(r1);
//        bg.add(r2);
//        bg.add(r3);
//        bg.add(r4);
//
//        JLabel l4 = new JLabel("Card Number: ");
//        l4.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l4.setBounds(100 , 300 , 200 , 30);
//        add(l4);
//        JLabel l5 = new JLabel("(Your 16-digit card no.)");
//        l5.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l5.setBounds(100 , 330 , 300 , 20);
//        add(l5);
//
//        JLabel l6 = new JLabel("XXXX-XXXX-XXXX-1234 ");
//        l6.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l6.setBounds(350 , 300 , 250 , 30);
//        add(l6);
//        JLabel l7 = new JLabel("(It would appear on ATM card and Cheque Book)");
//        l7.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l7.setBounds(350 , 330 , 500 , 20);
//        add(l7);
//
//        JLabel l8 = new JLabel("PIN : ");
//        l8.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l8.setBounds(100 , 370 , 200 , 30);
//        add(l8);
//        JLabel l9 = new JLabel("XXXX");
//        l9.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l9.setBounds(350 , 370 , 200 , 30);
//        add(l9);
//        JLabel l10 = new JLabel("(4 digit password)");
//        l10.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l10.setBounds(100 , 400 , 200 , 30);
//        add(l10);
//
//        JLabel l11 = new JLabel("Services Required: ");
//        l11.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l11.setBounds(100 , 450 , 200 , 30);
//        add(l11);
//        c1 = new JCheckBox("ATM Card");
//        c1.setFont(new Font("Raleway" , Font.BOLD , 16));
//        c1.setBackground(new Color(215 , 252, 252));
//        c1.setBounds(100 , 490 , 150 , 30);
//        add(c1);
//        c2 = new JCheckBox("Internet Banking");
//        c2.setFont(new Font("Raleway" , Font.BOLD , 16));
//        c2.setBackground(new Color(215 , 252, 252));
//        c2.setBounds(350 , 490 , 200 , 30);
//        add(c2);
//        c3 = new JCheckBox("Mobile Banking");
//        c3.setFont(new Font("Raleway" , Font.BOLD , 16));
//        c3.setBackground(new Color(215 , 252, 252));
//        c3.setBounds(100 , 530 , 150 , 30);
//        add(c3);
//        c4 = new JCheckBox("Email & SMS Alerts");
//        c4.setFont(new Font("Raleway" , Font.BOLD , 16));
//        c4.setBackground(new Color(215 , 252, 252));
//        c4.setBounds(350 , 530 , 300 , 30);
//        add(c4);
//        c5 = new JCheckBox("Cheque Book");
//        c5.setFont(new Font("Raleway" , Font.BOLD , 16));
//        c5.setBackground(new Color(215 , 252, 252));
//        c5.setBounds(100 , 570 , 150 , 30);
//        add(c5);
//        c6 = new JCheckBox("E-Statement");
//        c6.setFont(new Font("Raleway" , Font.BOLD , 16));
//        c6.setBackground(new Color(215 , 252, 252));
//        c6.setBounds(350 , 570 , 200 , 30);
//        add(c6);
//
//        JCheckBox c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge.", true);
//        c7.setFont(new Font("Raleway" , Font.BOLD , 14));
//        c7.setBackground(new Color(215 , 252, 252));
//        c7.setBounds(100 , 620 , 600 , 20);
//        add(c7);
//
//        JLabel l12 = new JLabel("Form No:-");
//        l12.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l12.setBounds(700 , 20 , 100 , 30);
//        add(l12);
//        JLabel l13 = new JLabel("1234");
//        l13.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l13.setBounds(780 , 20 , 100 , 30);
//        add(l13);
//
//        s = new JButton("Submit");
//        s.setFont(new Font("Raleway" , Font.BOLD , 14));
//        s.setBackground(Color.BLACK);
//        s.setForeground(Color.WHITE);
//        s.setBounds(420 , 720 , 100 , 30);
//        add(s);
//        c = new JButton("Cancel");
//        c.setFont(new Font("Raleway" , Font.BOLD , 14));
//        c.setBackground(Color.BLACK);
//        c.setForeground(Color.WHITE);
//        c.setBounds(420 , 720 , 100 , 30);
//        add(c);
//
//
//
//
//
//
//
//        getContentPane().setBackground(new Color(215 , 252, 252));
//        setSize(850 , 800);
//        setLocation(400 , 20);
//        setLayout(null);
//        setVisible(true);
//    }
//    static void main(String[] args) {
//        new Signup3();
//    }
//}




package bank;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6;
    JButton submit, cancel;
    String formno;

    Signup3(String formno) {

        this.formno = formno;

        setTitle("Bank Management System");
        setSize(900, 820);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Main Background
        getContentPane().setBackground(new Color(244, 247, 252));

        // ================= HEADER =================
        JPanel header = new JPanel();
        header.setBounds(0, 0, 900, 100);
        header.setBackground(new Color(25, 118, 210));
        header.setLayout(null);
        add(header);

        JLabel title = new JLabel("BANK MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBounds(220, 30, 500, 35);
        header.add(title);

        // ================= CARD PANEL =================
        JPanel card = new JPanel();
        card.setBounds(50, 120, 780, 620);
        card.setBackground(Color.WHITE);
        card.setLayout(null);
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 20, 20, 20)));
        add(card);

        // Page Heading
        JLabel page = new JLabel("Page 3 : Account Details");
        page.setFont(new Font("Segoe UI", Font.BOLD, 24));
        page.setForeground(new Color(25, 118, 210));
        page.setBounds(250, 10, 350, 30);
        card.add(page);

        // ================= ACCOUNT TYPE =================
        JLabel accountTitle = new JLabel("ACCOUNT TYPE");
        accountTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        accountTitle.setForeground(new Color(25, 118, 210));
        accountTitle.setBounds(40, 60, 200, 30);
        card.add(accountTitle);

        JPanel accountPanel = new JPanel();
        accountPanel.setLayout(null);
        accountPanel.setBackground(Color.WHITE);
        accountPanel.setBorder(
                BorderFactory.createTitledBorder("Select Account Type"));
        accountPanel.setBounds(40, 90, 680, 110);
        card.add(accountPanel);

        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit Account");

        JRadioButton[] radios = {r1, r2, r3, r4};

        for (JRadioButton rb : radios) {
            rb.setBackground(Color.WHITE);
            rb.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        }

        r1.setBounds(20, 30, 180, 30);
        r2.setBounds(330, 30, 250, 30);
        r3.setBounds(20, 70, 180, 30);
        r4.setBounds(330, 70, 250, 30);

        accountPanel.add(r1);
        accountPanel.add(r2);
        accountPanel.add(r3);
        accountPanel.add(r4);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);
        bg.add(r4);

        // ================= CARD DETAILS =================
        JLabel cardNo = new JLabel("Card Number");
        cardNo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cardNo.setBounds(40, 230, 150, 25);
        card.add(cardNo);

        JTextField cardField = new JTextField("XXXX XXXX XXXX 1234");
        cardField.setEditable(false);
        cardField.setFont(new Font("Consolas", Font.BOLD, 18));
        cardField.setBounds(250, 225, 250, 40);
        cardField.setBackground(new Color(245, 245, 245));
        card.add(cardField);

        JLabel pinLabel = new JLabel("PIN");
        pinLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        pinLabel.setBounds(40, 290, 100, 25);
        card.add(pinLabel);

        JTextField pinField = new JTextField("XXXX");
        pinField.setEditable(false);
        pinField.setFont(new Font("Consolas", Font.BOLD, 18));
        pinField.setBounds(250, 285, 120, 40);
        pinField.setBackground(new Color(245, 245, 245));
        card.add(pinField);

        // ================= SERVICES =================
        JLabel serviceTitle = new JLabel("SERVICES REQUIRED");
        serviceTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        serviceTitle.setForeground(new Color(25, 118, 210));
        serviceTitle.setBounds(40, 350, 250, 30);
        card.add(serviceTitle);

        JPanel servicePanel = new JPanel();
        servicePanel.setLayout(null);
        servicePanel.setBackground(Color.WHITE);
        servicePanel.setBorder(
                BorderFactory.createTitledBorder("Select Services"));
        servicePanel.setBounds(40, 385, 680, 130);
        card.add(servicePanel);

        c1 = new JCheckBox("ATM Card");
        c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking");
        c4 = new JCheckBox("Email & SMS Alerts");
        c5 = new JCheckBox("Cheque Book");
        c6 = new JCheckBox("E-Statement");

        JCheckBox[] checks = {c1, c2, c3, c4, c5, c6};

        for (JCheckBox cb : checks) {
            cb.setBackground(Color.WHITE);
            cb.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        }

        c1.setBounds(20, 30, 180, 25);
        c2.setBounds(330, 30, 200, 25);
        c3.setBounds(20, 70, 180, 25);
        c4.setBounds(330, 70, 220, 25);
        c5.setBounds(20, 100, 180, 25);
        c6.setBounds(330, 100, 180, 25);

        servicePanel.add(c1);
        servicePanel.add(c2);
        servicePanel.add(c3);
        servicePanel.add(c4);
        servicePanel.add(c5);
        servicePanel.add(c6);

        JCheckBox declaration = new JCheckBox(
                "I hereby declare that the entered details are correct.");
        declaration.setSelected(true);
        declaration.setBackground(Color.WHITE);
        declaration.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        declaration.setBounds(40, 540, 500, 25);
        card.add(declaration);

        // ================= BUTTONS =================
        submit = new JButton("Submit");
        submit.setBounds(250, 570, 140, 42);
        submit.setBackground(new Color(25, 118, 210));
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Segoe UI", Font.BOLD, 15));
        submit.setFocusPainted(false);
        submit.addActionListener(this);

        cancel = new JButton("Cancel");
        cancel.setBounds(420, 570, 140, 42);
        cancel.setBackground(new Color(97, 97, 97));
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        cancel.setFocusPainted(false);
        cancel.addActionListener(this);

        card.add(submit);
        card.add(cancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String atype = null;
        if(r1.isSelected()){
            atype = "Saving Account";
        } else if (r2.isSelected()) {
            atype = "Fixed Deposit Account";
        } else if (r3.isSelected()) {
            atype = "Current Account";
        } else if (r4.isSelected()) {
            atype = "Recurring Deposit Account";
        }
        Random ran = new Random();
        long first7 = (ran.nextLong()% 90000000L) + 5040936000000000L;
        String cardno = "" + Math.abs(first7);

        long first3 = (ran.nextLong()% 9000L) + 1000L;
        String pin = "" + Math.abs(first3);

        String fac = "";
        if(c1.isSelected()) {
            fac = fac + " ATM Card";
        }else if (c2.isSelected()) {
            fac = fac + " Internet Banking";
        }else if (c3.isSelected()) {
            fac = fac + " Mobile Banking";
        }else if (c4.isSelected()) {
            fac = fac + " Email & SMS Alerts";
        }else if (c5.isSelected()) {
            fac = fac + " Cheque Book";
        }else if (c6.isSelected()) {
            fac = fac + " E-Statement";
        }
        try{
            if(e.getSource()==submit){
                if (atype.equals("")){
                    JOptionPane.showMessageDialog(null , "Account Type is Required");

                }else{
                    Conn c1 = new Conn();
                    String q1 = "insert into signupthree values('"+formno+"', '"+atype+"', '"+cardno+"', '"+pin+"', '"+fac+"')";
                    String q2 = "insert into login values('"+formno+"', '"+cardno+"', '"+pin+"')";
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null , "Card Number: " + cardno + "\nPIN: " + pin);
                    new Deposit(pin);
                    setVisible(false);

                }
            }
                else if (e.getSource() == cancel) {
                    System.exit(0);
                }

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }


    }

    public static void main(String[] args) {
        new Signup3("");
    }
}