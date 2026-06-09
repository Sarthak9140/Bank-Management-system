package bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {
    JButton b1 , b2 ;
    TextField t1;
    String pin;

    Withdrawl(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550 , 830 , Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0 , 0 , 1550 , 830);
        add(image);

        JLabel l1 = new JLabel("MAXIMUM DAILY WITHDRAWL IS RS. 10,000");
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(460 , 180, 400 , 35);
        l1.setForeground(Color.WHITE);
        image.add(l1);
        JLabel l2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(460 , 220, 400 , 35);
        l2.setForeground(Color.WHITE);
        image.add(l2);

        t1 = new TextField();
        t1.setBounds(460 , 260 , 320 , 35);
        t1.setFont(new Font("System", Font.BOLD, 16));
        t1.setBackground(new Color(65 , 125 , 128));
        t1.setForeground(Color.WHITE);
        image.add(t1);

        b1 = new JButton("Withdraw");
        b1.setBounds(700 , 360 , 150 , 35);
        b1.setFont(new Font("System", Font.BOLD, 16));
        b1.setBackground(new Color(65 , 125 , 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        image.add(b1);

        b2 = new JButton("Back");
        b2.setBounds(700 , 406 , 150 , 35);
        b2.setFont(new Font("System", Font.BOLD, 16));
        b2.setBackground(new Color(65 , 125 , 128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        image.add(b2);

        setLayout(null);
        setSize(1550 , 1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            String amount  = t1.getText();
            Date date = new Date();
            if(t1.getText().equals("")){
                JOptionPane.showMessageDialog(null , "Please enter the amount you want to withdraw");
            }
            else{
                Conn conn = new Conn();
                ResultSet rs = conn.statement.executeQuery("select * from bank where pin = '"+pin+"'");
                int balance = 0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(balance < Integer.parseInt(amount)){
                    JOptionPane.showMessageDialog(null , "You need deposited "+amount+" to Withdraw");

                }
                conn.statement.executeUpdate("insert into bank values('"+pin+"', '"+date+"', 'Withdraw', '"+amount+"')");
                JOptionPane.showMessageDialog(null , "Rs. "+amount+" Withdrawn Successfully");
                setVisible(false);
                new main_Class(pin);
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

    static void main(String[] args) {
        new Withdrawl("");
    }
}
