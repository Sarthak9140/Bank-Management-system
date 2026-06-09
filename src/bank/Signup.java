package bank;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JRadioButton r1, r2 , r3 , m1 , m2,m3;

    JTextField textname , textfname  , textemail  , textAdd , textCity , textPin , textState;
    JDateChooser datechooser ;
    JButton next ;

    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = " " + Math.abs(first4);

    Signup() {

        super("Bank Account Application");

        this.setLayout(null);

        getContentPane().setBackground(new Color(240,244,248));

        // Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(i2));
        logo.setBounds(50,20,80,80);
        add(logo);

        // Header
        JLabel heading = new JLabel("Bank Account Opening Form");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setBounds(220,20,500,40);
        add(heading);

        JLabel formLabel = new JLabel("Application No : " + first);
        formLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formLabel.setForeground(new Color(0,102,204));
        formLabel.setBounds(260,60,300,25);
        add(formLabel);

        JLabel pageLabel = new JLabel("Page 1 - Personal Details");
        pageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        pageLabel.setBounds(290,85,250,25);
        add(pageLabel);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(40,130,760,590);
        panel.setBorder(BorderFactory.createLineBorder(
                new Color(220,220,220),1));
        add(panel);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        int lx = 40;
        int fx = 240;
        int fw = 420;
        int fh = 35;
        int y = 25;
        int gap = 50;

        // Name
        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setFont(labelFont);
        nameLabel.setBounds(lx,y,150,30);
        panel.add(nameLabel);

        textname = new JTextField();
        textname.setFont(fieldFont);
        textname.setBounds(fx,y,fw,fh);
        panel.add(textname);

        y += gap;

        // Father's Name
        JLabel fnameLabel = new JLabel("Father's Name");
        fnameLabel.setFont(labelFont);
        fnameLabel.setBounds(lx,y,150,30);
        panel.add(fnameLabel);

        textfname = new JTextField();
        textfname.setFont(fieldFont);
        textfname.setBounds(fx,y,fw,fh);
        panel.add(textfname);

        y += gap;

        // Gender
        JLabel genderLabel = new JLabel("Gender");
        genderLabel.setFont(labelFont);
        genderLabel.setBounds(lx,y,150,30);
        panel.add(genderLabel);

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        r3 = new JRadioButton("Others");

        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);
        r3.setBackground(Color.WHITE);

        r1.setBounds(fx,y,80,30);
        r2.setBounds(fx+100,y,90,30);
        r3.setBounds(fx+220,y,90,30);

        panel.add(r1);
        panel.add(r2);
        panel.add(r3);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        y += gap;

        // DOB
        JLabel dobLabel = new JLabel("Date of Birth");
        dobLabel.setFont(labelFont);
        dobLabel.setBounds(lx,y,150,30);
        panel.add(dobLabel);

        datechooser = new JDateChooser();
        datechooser.setBounds(fx,y,fw,fh);
        panel.add(datechooser);

        y += gap;

        // Email
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(labelFont);
        emailLabel.setBounds(lx,y,150,30);
        panel.add(emailLabel);

        textemail = new JTextField();
        textemail.setFont(fieldFont);
        textemail.setBounds(fx,y,fw,fh);
        panel.add(textemail);

        y += gap;

        // Marital Status
        JLabel maritalLabel = new JLabel("Marital Status");
        maritalLabel.setFont(labelFont);
        maritalLabel.setBounds(lx,y,150,30);
        panel.add(maritalLabel);

        m1 = new JRadioButton("Married");
        m2 = new JRadioButton("Unmarried");
        m3 = new JRadioButton("Others");

        m1.setBackground(Color.WHITE);
        m2.setBackground(Color.WHITE);
        m3.setBackground(Color.WHITE);

        m1.setBounds(fx,y,90,30);
        m2.setBounds(fx+110,y,110,30);
        m3.setBounds(fx+250,y,90,30);

        panel.add(m1);
        panel.add(m2);
        panel.add(m3);

        ButtonGroup mg = new ButtonGroup();
        mg.add(m1);
        mg.add(m2);
        mg.add(m3);

        y += gap;

        // Address
        JLabel addLabel = new JLabel("Address");
        addLabel.setFont(labelFont);
        addLabel.setBounds(lx,y,150,30);
        panel.add(addLabel);

        textAdd = new JTextField();
        textAdd.setFont(fieldFont);
        textAdd.setBounds(fx,y,fw,fh);
        panel.add(textAdd);

        y += gap;

        // City
        JLabel cityLabel = new JLabel("City");
        cityLabel.setFont(labelFont);
        cityLabel.setBounds(lx,y,150,30);
        panel.add(cityLabel);

        textCity = new JTextField();
        textCity.setFont(fieldFont);
        textCity.setBounds(fx,y,fw,fh);
        panel.add(textCity);

        y += gap;

        // PIN
        JLabel pinLabel = new JLabel("PIN Code");
        pinLabel.setFont(labelFont);
        pinLabel.setBounds(lx,y,150,30);
        panel.add(pinLabel);

        textPin = new JTextField();
        textPin.setFont(fieldFont);
        textPin.setBounds(fx,y,fw,fh);
        panel.add(textPin);

        y += gap;

        // State
        JLabel stateLabel = new JLabel("State");
        stateLabel.setFont(labelFont);
        stateLabel.setBounds(lx,y,150,30);
        panel.add(stateLabel);

        textState = new JTextField();
        textState.setFont(fieldFont);
        textState.setBounds(fx,y,fw,fh);
        panel.add(textState);

        // Next Button
        next = new JButton("Next ➜");
        next.setFont(new Font("Segoe UI", Font.BOLD, 16));
        next.setBackground(new Color(0,123,255));
        next.setForeground(Color.WHITE);
        next.setFocusPainted(false);
        next.setBorderPainted(false);
        next.setBounds(650,735,120,40);
        next.addActionListener(this);
        add(next);

        setSize(850,820);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String formno = first;
        String name = textname.getText();
        String fname = textfname.getText();
        String dob = ((JTextField) datechooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(r1.isSelected()){
            gender = "Male";
        } else if (r2.isSelected()) {
            gender = "Female";
        }
        else {
            gender = "Others";
        }
        String email = textemail.getText();
        String marital = null;
        if(m1.isSelected()){
            marital = "Married";
        } else if (m2.isSelected()) {
            marital = "Unmarried";
        }
        else {
            marital = "Others";
        }
        String address = textAdd.getText();
        String city = textCity.getText();
        String pin = textPin.getText();
        String state = textState.getText();

        try{
            if(textname.getText().equals("")){
                JOptionPane.showMessageDialog(null , "All Feild are Required");
            } else {
                Conn conn1 = new Conn();
                String q = "insert into signup values('"+formno+"', '"+name+"', '"+fname+"', '"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                conn1.statement.executeUpdate(q);
                new Signup2(first);
                setVisible(false);

            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    public static void main(String[] args) {
        new Signup();
    }


}