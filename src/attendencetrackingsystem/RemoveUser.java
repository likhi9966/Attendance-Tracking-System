package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveUser extends JFrame implements ActionListener {

    Choice choiceuserId;
    JButton delete, back;

    RemoveUser(){

        JLabel userName = new JLabel("UserID");
        userName.setBounds(50,50,150,30);
        userName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(userName);


        choiceuserId = new Choice();
        choiceuserId.setBounds(200,50,150,30);
        add(choiceuserId);

        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from login");
            while (resultSet.next()){
                choiceuserId.add(resultSet.getString("userId"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel username = new JLabel("User Name");
        username.setBounds(50,100,150,30);
        username.setFont(new Font("Tahoma",Font.BOLD,15));
        add(username);

        JLabel tusername = new JLabel();
        tusername.setBounds(200,100,150,30);
        add(tusername);

        JLabel password = new JLabel("Password");
        password.setBounds(50,150,150,30);
        password.setFont(new Font("Tahoma",Font.BOLD,15));
        add(password);

        JLabel tpassword = new JLabel();
        tpassword.setBounds(200,150,150,30);
        add(tpassword);


        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from login where userId = '"+choiceuserId.getSelectedItem()+"'");
            while (resultSet.next()){
                tusername.setText(resultSet.getString("username"));
                tpassword.setText(resultSet.getString("password"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        choiceuserId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery("select * from login where userId = '"+choiceuserId.getSelectedItem()+"'");
                    while (resultSet.next()) {
                        tusername.setText(resultSet.getString("username"));
                        tpassword.setText(resultSet.getString("password"));
                    }
                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        delete = new JButton("Delete");
        delete.setBounds(80,300,100,30);
        delete.setBackground(Color.black);
        delete.setForeground(Color.white);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(220,300,100,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);


        setSize(1000,400);
        setLocation(300,300);
        setLayout(null);
        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==delete){
            try{
                conn c = new conn();
                String selectedUserId = choiceuserId.getSelectedItem();
                if(selectedUserId.equals("0")) {
                    JOptionPane.showMessageDialog(null, "Admin Can't Be Deleted.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    String query = "delete from login where userId = '"+selectedUserId+"'";
                    c.statement.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Deleted successfully", "Deleted",JOptionPane.INFORMATION_MESSAGE);
                    setVisible(false);
                    new AdminDashboard();
                    setVisible(false);
                }
            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new RemoveUser();
    }
}