package bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangePin extends JFrame implements ActionListener {
    JButton b1 , b2;
    JPasswordField p1 , p2;
    String pin;

    ChangePin(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550 , 830 , Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0 , 0 , 1550 , 830);
        add(image);

        JLabel l1 = new JLabel("CHANGE YOUR PIN");
        l1.setFont(new Font("System", Font.BOLD, 22));
        l1.setBounds(500 , 180, 400 , 35);
        l1.setForeground(Color.WHITE);
        image.add(l1);

        JLabel l2 = new JLabel("ENTER NEW PIN");
        l2.setFont(new Font("System", Font.BOLD, 16));
        l2.setBounds(430 , 220, 150 , 35);
        l2.setForeground(Color.WHITE);
        image.add(l2);

        p1 = new JPasswordField();
        p1.setBounds(600 , 220 , 200 , 35);
        p1.setFont(new Font("System", Font.BOLD, 16));
        p1.setBackground(new Color(65 , 125 , 128));
        p1.setForeground(Color.WHITE);
        image.add(p1);

        JLabel l3 = new JLabel("RE-ENTER NEW PIN");
        l3.setFont(new Font("System", Font.BOLD, 16));
        l3.setBounds(430 , 270, 400 , 35);
        l3.setForeground(Color.WHITE);
        image.add(l3);

        p2 = new JPasswordField();
        p2.setBounds(600 , 270 , 200 , 35);
        p2.setFont(new Font("System", Font.BOLD, 16));
        p2.setBackground(new Color(65 , 125 , 128));
        p2.setForeground(Color.WHITE);
        image.add(p2);

        b1 = new JButton("Save");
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
        setLocation(0 ,0 );
        setSize(1550 , 1080);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b2){
            dispose();
            new main_Class(pin);
            return;
        }

        try {

            String pin1 = String.valueOf(p1.getPassword());
            String pin2 = String.valueOf(p2.getPassword());

            if(pin1.isEmpty()){
                JOptionPane.showMessageDialog(
                        null,
                        "Please enter new PIN"
                );
                return;
            }

            if(pin2.isEmpty()){
                JOptionPane.showMessageDialog(
                        null,
                        "Please confirm your PIN"
                );
                return;
            }

            if(!pin1.equals(pin2)){
                JOptionPane.showMessageDialog(
                        null,
                        "PIN and Confirm PIN do not match"
                );
                return;
            }

            if(!pin1.matches("\\d{4}")){
                JOptionPane.showMessageDialog(
                        null,
                        "PIN must be exactly 4 digits"
                );
                return;
            }

            Conn c = new Conn();

            String q1 =
                    "update bank set pin='" + pin1 +
                            "' where pin='" + pin + "'";

            String q2 =
                    "update login set pin='" + pin1 +
                            "' where pin='" + pin + "'";

            String q3 =
                    "update signupthree set pin='" + pin1 +
                            "' where pin='" + pin + "'";

            c.statement.executeUpdate(q1);
            c.statement.executeUpdate(q2);
            c.statement.executeUpdate(q3);

            JOptionPane.showMessageDialog(
                    null,
                    "PIN changed successfully"
            );

            dispose();

            new main_Class(pin1);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    ex.getMessage()
            );

            ex.printStackTrace();
        }
    }

    static void main(String[] args) {
            new ChangePin("");
    }
}
