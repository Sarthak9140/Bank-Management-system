package bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_Class extends JFrame implements ActionListener {
    JButton b1 , b2 , b3 , b4 , b5 , b6 , b7 ;
    String pin;
    main_Class(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550 , 830 , Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0 , 0 , 1550 , 830);
        add(image);

        JLabel l1 = new JLabel("Please Select Your Transaction");
        l1.setFont(new Font("System", Font.BOLD, 28));
        l1.setBounds(430 , 180, 700 , 35);
        l1.setForeground(Color.WHITE);
        image.add(l1);

        b1 = new JButton("DEPOSIT");
        b1.setBounds(410 , 274 , 150 , 35);
        b1.setFont(new Font("System", Font.BOLD, 16));
        b1.setBackground(new Color(65 , 125 , 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        image.add(b1);

        b2 = new JButton("CASH WITHDRAWL");
        b2.setBounds(650 , 274 , 200 , 35);
        b2.setFont(new Font("System", Font.BOLD, 16));
        b2.setBackground(new Color(65 , 125 , 128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        image.add(b2);

        b3 = new JButton("FAST CASH");
        b3.setBounds(410 , 318 , 150 , 35);
        b3.setFont(new Font("System", Font.BOLD, 16));
        b3.setBackground(new Color(65 , 125 , 128));
        b3.setForeground(Color.WHITE);
        b3.addActionListener(this);
        image.add(b3);

        b4 = new JButton("MINI STATEMENT");
        b4.setBounds(650 , 318 , 200 , 35);
        b4.setFont(new Font("System", Font.BOLD, 16));
        b4.setBackground(new Color(65 , 125 , 128));
        b4.setForeground(Color.WHITE);
        b4.addActionListener(this);
        image.add(b4);

        b5 = new JButton("PIN CHANGE");
        b5.setBounds(410 , 362 , 150 , 35);
        b5.setFont(new Font("System", Font.BOLD, 16));
        b5.setBackground(new Color(65 , 125 , 128));
        b5.setForeground(Color.WHITE);
        b5.addActionListener(this);
        image.add(b5);


        b6 = new JButton("BALANCE ENQUIRY");
        b6.setBounds(650 , 362 , 200 , 35);
        b6.setFont(new Font("System", Font.BOLD, 16));
        b6.setBackground(new Color(65 , 125 , 128));
        b6.setForeground(Color.WHITE);
        b6.addActionListener(this);
        image.add(b6);

        b7 = new JButton("EXIT");
        b7.setBounds(650 , 406 , 200 , 35);
        b7.setFont(new Font("System", Font.BOLD, 16));
        b7.setBackground(new Color(65 , 125 , 128));
        b7.setForeground(Color.WHITE);
        b7.addActionListener(this);
        image.add(b7);

        setLayout(null);
        setSize(1550 , 1080);
        setLocation(0,0);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if (e.getSource() == b1){
                new Deposit(pin);
                setVisible(false);
            }
            else if(e.getSource() == b7){
                System.exit(0);
            }
            else if(e.getSource() == b2){
                new Withdrawl(pin);
                setVisible(false);
            }else if(e.getSource() == b6) {
                new BalanceEnquiry(pin);
                setVisible(false);
            }else if(e.getSource() == b3) {
                new FastCash(pin);
                setVisible(false);
            }else if (e.getSource()==b5){
                new ChangePin(pin);
                setVisible(false);
            }

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    static void main(String[] args) {
       new main_Class("");
    }
}
