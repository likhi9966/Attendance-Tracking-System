package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class AddTeacher extends JFrame implements ActionListener {
    JTextField tfname,tlname, temail, tphone,tstudentId;
    JButton add,back;
    AddTeacher(){
        getContentPane().setBackground(new Color(225,127,0));

        JLabel heading = new JLabel("Add Teacher Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JLabel name = new JLabel("Teacher First Name");
        name.setBounds(50,150,200,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(250,150,200,30);
        tfname.setBackground(new Color(225,255,255));
        add(tfname);


        JLabel lname = new JLabel("Teacher Last Name");
        lname.setBounds(50,200,200,30);
        lname.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(lname);

        tlname = new JTextField();
        tlname.setBounds(250,200,200,30);
        tlname.setBackground(new Color(225,255,255));
        add(tlname);


        JLabel email = new JLabel("Email");
        email.setBounds(50,250,200,30);
        email.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(email);

        temail = new JTextField();
        temail.setBounds(250,250,200,30);
        temail.setBackground(new Color(225,255,255));
        add(temail);

        temail.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                String email = temail.getText().trim();
                if (!email.toLowerCase().endsWith("@gmail.com")) {
                    JOptionPane.showMessageDialog(AddTeacher.this, "Only Gmail addresses are accepted", "Error!", JOptionPane.ERROR_MESSAGE);
                    temail.requestFocusInWindow();
                }
            }
        });

        JLabel phone = new JLabel("Phone");
        phone.setBounds(50,350,200,30);
        phone.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(phone);

        tphone = new JTextField();
        tphone.setBounds(250,350,200,30);
        tphone.setBackground(new Color(225,255,255));
        add(tphone);

        JLabel studentId = new JLabel("Teacher ID");
        studentId.setBounds(50,400,200,30);
        studentId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(studentId);

        tstudentId = new JTextField();
        tstudentId.setBounds(250,400,200,30);
        tstudentId.setBackground(new Color(225,225,225));
        add(tstudentId);

        add = new JButton("Add");
        add.setBounds(450,550,150,40);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);


        back = new JButton("Back");
        back.setBounds(250,550,150,40);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);


        setSize(900,700);
        setLayout(null);
        setLocation(300,50);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (e.getSource() == add){
            String first_name = tfname.getText();
            String last_name = tlname.getText();
            String email = temail.getText();
            String phone_number = tphone.getText();
            String teacher_id = tstudentId.getText();

            try{
                conn c = new conn();
                String query = "insert into teachers values('"+teacher_id+"','"+first_name+"','"+last_name+"','"+email+"','"+phone_number+"')";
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
        new AddTeacher();
    }
}