package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddUser extends JFrame implements ActionListener {
    Random ran = new Random();
    int number = ran.nextInt(9999) + 1000;
    JTextField tusername,tpassword;
    JLabel tuserId;
    JButton add,back;
    AddUser(){
        getContentPane().setBackground(new Color(225,127,0));

        JLabel heading = new JLabel("Add User");
        heading.setBounds(250,20,500,50);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JLabel userName = new JLabel("User Name");
        userName.setBounds(130,80,150,30);
        userName.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(userName);

        tusername = new JTextField();
        tusername.setBounds(270,80,150,30);
        tusername.setBackground(new Color(225,255,255));
        add(tusername);

        JLabel password = new JLabel("Password");
        password.setBounds(130,130,150,30);
        password.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(password);

        tpassword = new JTextField();
        tpassword.setBounds(270,130,150,30);
        tpassword.setBackground(new Color(225,255,255));
        add(tpassword);

        JLabel userId = new JLabel("User ID");
        userId.setBounds(180,170,150,30);
        userId.setFont(new Font("SAN_SERIF", Font.BOLD,15));
        add(userId);

        tuserId= new JLabel(""+number);
        tuserId.setBounds(270,170,150,30);
        tuserId.setFont(new Font("SAN_SARIF", Font.BOLD,20));
        tuserId.setForeground(Color.RED);
        add(tuserId);

        add = new JButton("Add");
        add.setBounds(200,250,90,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);


        back = new JButton("Back");
        back.setBounds(300,250,90,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(600,350);
        setLayout(null);
        setLocation(300,50);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == add){
            String username = tusername.getText();
            String password= tpassword.getText();
            String userId = tuserId.getText();

            try{
                conn c = new conn();
                String query = "insert into login values('"+username+"','"+password+"','"+userId+"')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Details add successfully");
                dispose();
            }catch (Exception E){
                E.printStackTrace();
            }
        } else {
            dispose();
        }
    }
    public static void main(String[] args) {
        new AddUser();
    }
}