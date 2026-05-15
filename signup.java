package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class signup extends JFrame implements ActionListener {
    JRadioButton r1,r2,r3,m1,m2,m3;
    JButton next;
    JTextField textname,textFName,textEmail,textMs,textAdd,textPin,textState;
    JDateChooser dateChooser;
    Random ran= new Random();
    long first4=(ran.nextLong()% 9000L) +1000L;

    String first=" " + Math.abs(first4);
    signup(){
        super("APPLICATION FORM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 5, 100, 100);
        add(image);

        JLabel label1=new JLabel("APPLICATION FORM NO:"+ first);
        label1.setBounds(160,28,600,30);
        label1.setFont(new Font("Raleway",Font.BOLD,35));
        add(label1);

        JLabel label2=new JLabel("page 1");
        label2.setBounds(300,60,300,25);
        label2.setFont(new Font("Raleway",Font.BOLD,20));
        add(label2);

        JLabel label3=new JLabel("personal Details");
        label3.setBounds(275,80,300,30);
        label3.setFont(new Font("Raleway",Font.BOLD,25));
        add(label3);

        JLabel labelName = new JLabel("Name: ");
        labelName.setFont(new Font("Ralway",Font.BOLD,20));
        labelName.setBounds(115,160,150,25);
        add(labelName);

        textname=new JTextField();
        textname.setFont(new Font("Ralway",Font.BOLD,15));
        textname.setBounds(270,160,400,30);
        add(textname);

        JLabel labelFName = new JLabel("Father Name: ");
        labelFName.setFont(new Font("Ralway",Font.BOLD,20));
        labelFName.setBounds(115,200,150,25);
        add(labelFName);

        textFName=new JTextField();
        textFName.setFont(new Font("Ralway",Font.BOLD,15));
        textFName.setBounds(270,200,400,30);
        add(textFName);

        JLabel DOB= new JLabel("Date of Birth:");
        DOB.setFont(new Font("Ralway",Font.BOLD,20));
        DOB.setBounds(115,240,150,25);
        add(DOB);

        dateChooser= new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(270,240,400,30);
        add(dateChooser);

        JLabel labelG = new JLabel("Gender:");
        labelG.setFont(new Font("Ralway",Font.BOLD,20));
        labelG.setBounds(115,290,150,25);
        add(labelG);

        r1= new JRadioButton("male");
        r1.setFont(new Font("Ralway",Font.BOLD,14));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(270,290,100,25);
        add(r1);

        r2= new JRadioButton("female");
        r2.setFont(new Font("Ralway",Font.BOLD,14));
        r2.setBackground(new Color(222,255,228));
        r2.setBounds(350,290,100,25);
        add(r2);

        r3= new JRadioButton("other");
        r3.setFont(new Font("Ralway",Font.BOLD,14));
        r3.setBackground(new Color(222,255,228));
        r3.setBounds(450,290,100,25);
        add(r3);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);
        buttonGroup.add(r3);

        JLabel labelEmail= new JLabel("Email address:");
        labelEmail.setFont(new Font("Ralway",Font.BOLD,20));
        labelEmail.setBounds(115,340,150,25);
        add(labelEmail);

        textEmail=new JTextField();
        textEmail.setFont(new Font("Ralway",Font.BOLD,15));
        textEmail.setBounds(270,340,400,30);
        add(textEmail);

        JLabel labelMs= new JLabel("Marital status:");
        labelMs.setFont(new Font("Ralway",Font.BOLD,20));
        labelMs.setBounds(115,390,150,25);
        add(labelMs);

        m1= new JRadioButton("married");
        m1.setFont(new Font("Ralway",Font.BOLD,14));
        m1.setBackground(new Color(222,255,228));
        m1.setBounds(270,390,100,25);
        add(m1);

        m2= new JRadioButton("unmarried");
        m2.setFont(new Font("Ralway",Font.BOLD,14));
        m2.setBackground(new Color(222,255,228));
        m2.setBounds(370,390,100,25);
        add(m2);

        m3= new JRadioButton("other");
        m3.setFont(new Font("Ralway",Font.BOLD,14));
        m3.setBackground(new Color(222,255,228));
        m3.setBounds(470,390,100,25);
        add(m3);

        ButtonGroup buttonGroup1= new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);



        JLabel labelAdd= new JLabel("Address:");
        labelAdd.setFont(new Font("Ralway",Font.BOLD,20));
        labelAdd.setBounds(115,440,150,25);
        add(labelAdd);

        textAdd=new JTextField();
        textAdd.setFont(new Font("Ralway",Font.BOLD,15));
        textAdd.setBounds(270,440,400,30);
        add(textAdd);

        JLabel labelPin= new JLabel("Pin code:");
        labelPin.setFont(new Font("Ralway",Font.BOLD,20));
        labelPin.setBounds(115,490,150,25);
        add(labelPin);

        textPin=new JTextField();
        textPin.setFont(new Font("Ralway",Font.BOLD,15));
        textPin.setBounds(270,490,400,30);
        add(textPin);

        JLabel labelState= new JLabel("State:");
        labelState.setFont(new Font("Ralway",Font.BOLD,20));
        labelState.setBounds(115,540,150,25);
        add(labelState);

        textState=new JTextField();
        textState.setFont(new Font("Ralway",Font.BOLD,15));
        textState.setBounds(270,540,400,30);
        add(textState);

        next = new JButton("next");
        next.setFont(new Font("Ralway",Font.BOLD,20));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(570,590,100,25);
        next.addActionListener(this);
        add(next);



        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String formno= first;
        String name=textname.getText();
        String fname= textFName.getText();
        String DOB= ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(r1.isSelected()){
            gender="male";
        }else if(r2.isSelected()){
            gender="female";
        } else if (r3.isSelected()) {
            gender="other";
        }
        String email= textEmail.getText();
        String marital=null;
        if (m1.isSelected()){
            marital="married";
        } else if (m2.isSelected()) {
            marital="unmarried";
        } else if (m3.isSelected()) {
            marital="other";
        }
        String address = textAdd.getText();
        String pincode=textPin.getText();
        String state=textState.getText();

        try{
            if (textname.getText().equals("")){
                JOptionPane.showMessageDialog(null,"fill all the fields");
            } else  {
                Con con1 =new Con();
                String q= "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+DOB+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+pincode+"','"+state+"')";
                con1.statement.executeUpdate(q);
                new signup2(formno);
                setVisible(false);

            }

        }catch (Exception E){
            E.printStackTrace();
        }

    }

    public static void main(String[] args){
        new signup();
    }
}
