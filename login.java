package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener{
    JLabel label1,label2,label3;
    JTextField textField2;
    JPasswordField passwordField3;
    JButton Button1,Button2,Button3;

    login() {
        super("bank management system");


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(300, 8, 100, 100);
        add(image);

        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(85, 85, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(550, 340, 100, 100);
        add(iimage);




        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGrade", Font.BOLD, 38));
        label1.setBounds(200, 120, 450, 40);
        add(label1);

        label2 = new JLabel("CARD N0:");
        label2.setFont(new Font("Railway", Font.BOLD, 20));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150, 195, 300, 20);
        add(label2);

        textField2 = new JTextField(15);
        textField2.setBounds(260, 195, 230, 30);
        textField2.setFont(new Font("Arail", Font.BOLD, 14));
        add(textField2);


        label3 = new JLabel("PIN NO:");
        label3.setFont(new Font("Railway", Font.BOLD, 20));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150, 255, 300, 20);
        add(label3);

        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(260, 255, 230, 30);
        passwordField3.setFont(new Font("Arail", Font.BOLD, 14));
        add(passwordField3);

        Button1 = new JButton("login");
        Button1.setFont(new Font("Railway", Font.BOLD, 20));
        Button1.setForeground(Color.WHITE);
        Button1.setBackground(Color.BLACK);
        Button1.setBounds(250, 320, 90, 25);
        Button1.addActionListener(this);
        add(Button1);

        Button2 = new JButton("CLEAR");
        Button2.setFont(new Font("Railway", Font.BOLD, 20));
        Button2.setForeground(Color.WHITE);
        Button2.setBackground(Color.BLACK);
        Button2.setBounds(400, 320, 100, 25);
        Button2.addActionListener(this);
        add(Button2);

        Button3 = new JButton("SIGN UP");
        Button3.setFont(new Font("Railway", Font.BOLD, 20));
        Button3.setForeground(Color.WHITE);
        Button3.setBackground(Color.BLACK);
        Button3.setBounds(265, 370, 230, 30);
        Button3.addActionListener(this);
        add(Button3);


        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0, 0, 850, 480);
        add(iiimage);

        setSize(850, 480);
        setLocation(280, 180);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {


        try {
            if (e.getSource() == Button1) {

                Con c = new Con();
                String cardno = textField2.getText();
                String pin = passwordField3.getText();
                String q = "select * from login where card_number='" + cardno + "' and pin = '" + pin + "'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()) {
                    setVisible(false);
                    new main_class(pin);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect card Number or PIN");
                }

            } else if (e.getSource() == Button2) {
                textField2.setText("");
                passwordField3.setText("");

            } else if (e.getSource() == Button3) {
                new signup();
                setVisible(false);

            }

        } catch (Exception E) {
            E.printStackTrace();
        }

    }

    public static void main(String[] args){

        new login();
    }
}

