//package bank;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//
//public class Signup2 extends JFrame implements ActionListener {
//
//String formno;
//JComboBox comboBox , cb2 , cb3 , cb4 , cb5 , cb6;
//JTextField tpan , tadhar;
//JRadioButton r1 , r2 , e1 , e2;
//JButton next;
//
//    Signup2(String first){
//        super("APPLICATION FORM");
//
//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
//        Image i2 = i1.getImage().getScaledInstance(100 ,100, Image.SCALE_DEFAULT);
//        ImageIcon i3 = new ImageIcon(i2);
//        JLabel image = new JLabel(i3);
//        image.setBounds(150 , 5 , 100 , 100);
//        add(image);
//
//        this.formno = formno;
//        JLabel label1 = new JLabel("Page 2 :-  Additional Information");
//        label1.setFont(new Font("Raleway" , Font.BOLD , 22));
//        label1.setBounds(300 , 60 , 600 , 40);
//        add(label1);
//
//        JLabel l3 = new JLabel("Religion:");
//        l3.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l3.setBounds(100 , 120 , 100 , 30);
//        add(l3);
//
//        String religion[] = {"Hindu" , "Muslim" , "Sikh" , "Christian" , "Other"};
//        comboBox = new JComboBox(religion);
//        comboBox.setBackground(new Color(252 , 208 , 76));
//        comboBox.setFont(new Font("Raleway" , Font.BOLD , 14));
//        comboBox.setBounds(350 , 120 , 320 , 30);
//        add(comboBox);
//
//        JLabel l4 = new JLabel("Category:");
//        l4.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l4.setBounds(100 , 170 , 100 , 30);
//        add(l4);
//
//        String category[] = {"General" , "OBC" , "SC" , "ST" , "Other"};
//        cb2 = new JComboBox(category);
//        cb2.setBackground(new Color(252 , 208 , 76));
//        cb2.setFont(new Font("Raleway" , Font.BOLD , 14));
//        cb2.setBounds(350 , 170 , 320 , 30);
//        add(cb2);
//
//        JLabel l5 = new JLabel("Income:");
//        l5.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l5.setBounds(100 , 220 , 100 , 30);
//        add(l5);
//
//        String income[] = {"Null" , "< 1,50,000" , "< 2,50,000" , "< 5,00,000" , "Upto 10,00,000" , "Above 10,00,000"};
//        cb3 = new JComboBox(income);
//        cb3.setBackground(new Color(252 , 208 , 76));
//        cb3.setFont(new Font("Raleway" , Font.BOLD , 14));
//        cb3.setBounds(350 , 220 , 320 , 30);
//        add(cb3);
//
//        JLabel l6 = new JLabel("Educational:");
//        l6.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l6.setBounds(100 , 220 , 150 , 30);
//        add(l6);
//        String education[] = {"Non-Graduate" , "Graduate" , "Post-Graduate" , "Doctrate" , "Other"};
//        cb4 = new JComboBox(education);
//        cb4.setBackground(new Color(252 , 208 , 76));
//        cb4.setFont(new Font("Raleway" , Font.BOLD , 14));
//        cb4.setBounds(350 , 270 , 320 , 30);
//        add(cb4);
//
//        JLabel l7 = new JLabel("Occupation:");
//        l7.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l7.setBounds(100 , 220 , 150 , 30);
//        add(l7);
//        String occupation[] = {"Salaried" , "Self-Employed" , "Business" , "Student" , "Retired" , "Other"};
//        cb5 = new JComboBox(occupation);
//        cb5.setBackground(new Color(252 , 208 , 76));
//        cb5.setFont(new Font("Raleway" , Font.BOLD , 14));
//        cb5.setBounds(350 , 340 , 320 , 30);
//        add(cb5);
//
//        JLabel l8 = new JLabel("Pan Number:");
//        l8.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l8.setBounds(100 , 390 , 150 , 30);
//        add(l8);
//        tpan = new JTextField();
//        tpan.setFont(new Font("Raleway" , Font.BOLD , 14));
//        tpan.setBounds(350 , 390 , 320 , 30);
//        add(tpan);
//
//        JLabel l9 = new JLabel("Adhar Number:");
//        l9.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l9.setBounds(100 , 440 , 200 , 30);
//        add(l9);
//        tadhar = new JTextField();
//        tadhar.setFont(new Font("Raleway" , Font.BOLD , 14));
//        tadhar.setBounds(350 , 440 , 320 , 30);
//        add(tadhar);
//
//        JLabel l10 = new JLabel("Senior Citizen :");
//        l10.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l10.setBounds(100 , 490 , 200 , 30);
//        add(l10);
//        r1 = new JRadioButton("Yes");
//        r1.setFont(new Font("Raleway" , Font.BOLD , 14));
//        r1.setBackground(new Color(252 , 208 , 76));
//        r1.setBounds(350 , 490 , 100 , 30);
//        add(r1);
//        r2 = new JRadioButton("No");
//        r2.setFont(new Font("Raleway" , Font.BOLD , 14));
//        r2.setBackground(new Color(252 , 208 , 76));
//        r2.setBounds(450 , 490 , 100 , 30);
//        add(r2);
//
//        ButtonGroup bg = new ButtonGroup();
//        bg.add(r1);
//        bg.add(r2);
//
//
//        JLabel l11 = new JLabel("Existing Account :");
//        l11.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l11.setBounds(100 , 540 , 200 , 30);
//        add(l10);
//        e1 = new JRadioButton("Yes");
//        e1.setFont(new Font("Raleway" , Font.BOLD , 14));
//        e1.setBackground(new Color(252 , 208 , 76));
//        e1.setBounds(350 , 540 , 100 , 30);
//        add(e1);
//        e2 = new JRadioButton("No");
//        e2.setFont(new Font("Raleway" , Font.BOLD , 14));
//        e2.setBackground(new Color(252 , 208 , 76));
//        e2.setBounds(450 , 540 , 100 , 30);
//        add(e2);
//
//        ButtonGroup bg1 = new ButtonGroup();
//        bg1.add(e1);
//        bg1.add(e2);
//
//        JLabel l12 = new JLabel("Form No :");
//        l12.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l12.setBounds(700 , 10 , 100 , 30);
//        add(l12);
//
//        JLabel l13 = new JLabel(formno);
//        l13.setFont(new Font("Raleway" , Font.BOLD , 18));
//        l13.setBounds(760 , 10 , 60 , 30);
//        add(l13);
//
//        next =  new JButton("Next");
//        next.setFont(new Font("Raleway" , Font.BOLD , 14));
//        next.setBackground(Color.WHITE);
//        next.setForeground(Color.BLACK);
//        next.setBounds(570 , 640 , 100 , 30);
//        next.addActionListener(this);
//        add(next);
//
//
//        setLayout(null);
//        setSize(850 , 800);
//        setLocation(450 , 80);
//        getContentPane().setBackground(new Color(252 , 208 , 76));
//        setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        String rel = (String) comboBox.getSelectedItem();
//        String cat = (String) cb2.getSelectedItem();
//        String inc = (String) cb3.getSelectedItem();
//        String edu = (String) cb4.getSelectedItem();
//        String occ = (String) cb5.getSelectedItem();
//        String pan = tpan.getText();
//        String adhar = tadhar.getText();
//        String senior = " ";
//        if (r1.isSelected()) {
//            senior = "Yes";
//        } else if (r2.isSelected()) {
//            senior = "No";
//        }
//        String eAccount = " ";
//        if (e1.isSelected()) {
//            eAccount = "Yes";
//        } else if (e2.isSelected()) {
//            eAccount = "No";
//        }
//
//        try{
//            if(tpan.getText().equals("") || tadhar.getText().equals("")){
//                JOptionPane.showMessageDialog(null , "Please fill all the required fields");
//            }else{
//                Conn c1 = new Conn();
//                String q = "insert into signuptwo values('"+formno+"', '"+rel+"', '"+cat+"', '"+inc+"', '"+edu+"', '"+occ+"', '"+pan+"', '"+adhar+"', '"+senior+"', '"+eAccount+"')";
//                c1.statement.executeUpdate(q);
//                new Signup3(formno);
//                setVisible(false);
//            }
//
//        } catch (Exception ex) {
//            throw new RuntimeException(ex);
//        }
//    }
//
//    public static void main(String[] args) {
//            new Signup().setVisible(true);
//        }
//}


package bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {

    String formno;
    JComboBox comboBox , cb2 , cb3 , cb4 , cb5 , cb6;
    JTextField tpan , tadhar;
    JRadioButton r1 , r2 , e1 , e2;
    JButton next;

    Signup2(String first) {
        super("Application Form - Page 2");

        this.formno = first;

        setLayout(null);
        getContentPane().setBackground(new Color(240, 244, 248));

        // Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(i2));
        logo.setBounds(60, 20, 80, 80);
        add(logo);

        // Main Heading
        JLabel heading = new JLabel("Additional Details");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(33, 37, 41));
        heading.setBounds(280, 30, 350, 40);
        add(heading);

        JLabel subHeading = new JLabel("Page 2 of Account Opening Form");
        subHeading.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subHeading.setForeground(Color.GRAY);
        subHeading.setBounds(285, 65, 300, 20);
        add(subHeading);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(50, 120, 730, 560);
        panel.setBorder(BorderFactory.createLineBorder(new Color(220,220,220),1));
        add(panel);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        int labelX = 40;
        int fieldX = 250;
        int width = 350;
        int height = 35;
        int y = 30;
        int gap = 55;

        // Religion
        JLabel l3 = new JLabel("Religion");
        l3.setFont(labelFont);
        l3.setBounds(labelX,y,150,30);
        panel.add(l3);

        String religion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        comboBox = new JComboBox(religion);
        comboBox.setFont(fieldFont);
        comboBox.setBounds(fieldX,y,width,height);
        panel.add(comboBox);

        y += gap;

        // Category
        JLabel l4 = new JLabel("Category");
        l4.setFont(labelFont);
        l4.setBounds(labelX,y,150,30);
        panel.add(l4);

        String category[]={"General","OBC","SC","ST","Other"};
        cb2 = new JComboBox(category);
        cb2.setFont(fieldFont);
        cb2.setBounds(fieldX,y,width,height);
        panel.add(cb2);

        y += gap;

        // Income
        JLabel l5 = new JLabel("Income");
        l5.setFont(labelFont);
        l5.setBounds(labelX,y,150,30);
        panel.add(l5);

        String income[]={"< 1,50,000","< 2,50,000","< 5,00,000","Upto 10,00,000","Above 10,00,000"};
        cb3 = new JComboBox(income);
        cb3.setFont(fieldFont);
        cb3.setBounds(fieldX,y,width,height);
        panel.add(cb3);

        y += gap;

        // Education
        JLabel l6 = new JLabel("Education");
        l6.setFont(labelFont);
        l6.setBounds(labelX,y,150,30);
        panel.add(l6);

        String education[]={"Non-Graduate","Graduate","Post-Graduate","Doctorate","Other"};
        cb4 = new JComboBox(education);
        cb4.setFont(fieldFont);
        cb4.setBounds(fieldX,y,width,height);
        panel.add(cb4);

        y += gap;

        // Occupation
        JLabel l7 = new JLabel("Occupation");
        l7.setFont(labelFont);
        l7.setBounds(labelX,y,150,30);
        panel.add(l7);

        String occupation[]={"Salaried","Self-Employed","Business","Student","Retired","Other"};
        cb5 = new JComboBox(occupation);
        cb5.setFont(fieldFont);
        cb5.setBounds(fieldX,y,width,height);
        panel.add(cb5);

        y += gap;

        // PAN
        JLabel l8 = new JLabel("PAN Number");
        l8.setFont(labelFont);
        l8.setBounds(labelX,y,150,30);
        panel.add(l8);

        tpan = new JTextField();
        tpan.setFont(fieldFont);
        tpan.setBounds(fieldX,y,width,height);
        panel.add(tpan);

        y += gap;

        // Aadhaar
        JLabel l9 = new JLabel("Aadhaar Number");
        l9.setFont(labelFont);
        l9.setBounds(labelX,y,150,30);
        panel.add(l9);

        tadhar = new JTextField();
        tadhar.setFont(fieldFont);
        tadhar.setBounds(fieldX,y,width,height);
        panel.add(tadhar);

        y += gap;

        // Senior Citizen
        JLabel l10 = new JLabel("Senior Citizen");
        l10.setFont(labelFont);
        l10.setBounds(labelX,y,150,30);
        panel.add(l10);

        r1 = new JRadioButton("Yes");
        r2 = new JRadioButton("No");

        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);

        r1.setBounds(fieldX,y,80,30);
        r2.setBounds(fieldX+100,y,80,30);

        panel.add(r1);
        panel.add(r2);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        y += gap;

        // Existing Account
        JLabel l11 = new JLabel("Existing Account");
        l11.setFont(labelFont);
        l11.setBounds(labelX,y,150,30);
        panel.add(l11);

        e1 = new JRadioButton("Yes");
        e2 = new JRadioButton("No");

        e1.setBackground(Color.WHITE);
        e2.setBackground(Color.WHITE);

        e1.setBounds(fieldX,y,80,30);
        e2.setBounds(fieldX+100,y,80,30);

        panel.add(e1);
        panel.add(e2);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(e1);
        bg1.add(e2);

        // Form Number
        JLabel formLabel = new JLabel("Form No : " + formno);
        formLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formLabel.setBounds(600, 30, 200, 30);
        add(formLabel);

        // Next Button
        next = new JButton("NEXT ➜");
        next.setFont(new Font("Segoe UI", Font.BOLD, 16));
        next.setBackground(new Color(0,123,255));
        next.setForeground(Color.WHITE);
        next.setFocusPainted(false);
        next.setBorderPainted(false);
        next.setBounds(620, 710, 130, 40);
        next.addActionListener(this);
        add(next);

        setSize(850, 820);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        String rel = (String) comboBox.getSelectedItem();
        String cat = (String) cb2.getSelectedItem();
        String inc = (String) cb3.getSelectedItem();
        String edu = (String) cb4.getSelectedItem();
        String occ = (String) cb5.getSelectedItem();
        String pan = tpan.getText();
        String adhar = tadhar.getText();
        String senior = " ";
        if (r1.isSelected()) {
            senior = "Yes";
        } else if (r2.isSelected()) {
            senior = "No";
        }
        String eAccount = " ";
        if (e1.isSelected()) {
            eAccount = "Yes";
        } else if (e2.isSelected()) {
            eAccount = "No";
        }

        try{
            if(tpan.getText().equals("") || tadhar.getText().equals("")){
                JOptionPane.showMessageDialog(null , "Please fill all the required fields");
            }else{
                Conn c1 = new Conn();
                String q = "insert into signuptwo values('"+formno+"', '"+rel+"', '"+cat+"', '"+inc+"', '"+edu+"', '"+occ+"', '"+pan+"', '"+adhar+"', '"+senior+"', '"+eAccount+"')";
                c1.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void main(String[] args) {
        new Signup().setVisible(true);
    }
}
