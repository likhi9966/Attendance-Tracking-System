package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveSession extends JFrame implements ActionListener {

    Choice choiceStudentId;
    JButton delete, back;
    RemoveSession(){

        JLabel studentId = new JLabel("Session ID");
        studentId.setBounds(50,50,150,30);
        studentId.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentId);


        choiceStudentId = new Choice();
        choiceStudentId.setBounds(200,50,150,30);
        add(choiceStudentId);

        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from attendanceSessions");
            while (resultSet.next()){
                choiceStudentId.add(resultSet.getString("session_id"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel studentName = new JLabel("Course ID");
        studentName.setBounds(50,100,150,30);
        studentName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentName);

        JLabel tstudentName = new JLabel();
        tstudentName.setBounds(200,100,150,30);
        add(tstudentName);

        JLabel studentLastName = new JLabel("Session Date");
        studentLastName.setBounds(50,150,150,30);
        studentLastName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentLastName);

        JLabel tstudentLastName = new JLabel();
        tstudentLastName.setBounds(200,150,150,30);
        add(tstudentLastName);

        JLabel studentEmail = new JLabel("Start Time");
        studentEmail.setBounds(50,200,150,30);
        studentEmail.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentEmail);

        JLabel tstudentEmail = new JLabel();
        tstudentEmail.setBounds(200,200,150,30);
        add(tstudentEmail);

        JLabel studentPhone = new JLabel("End Time");
        studentPhone.setBounds(50,250,150,30);
        studentPhone.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentPhone);

        JLabel tstudentPhone = new JLabel();
        tstudentPhone.setBounds(200,250,100,30);
        add(tstudentPhone);

        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from attendanceSessions where session_id = '"+choiceStudentId.getSelectedItem()+"'");
            while (resultSet.next()){
                tstudentName.setText(resultSet.getString("course_id"));
                tstudentLastName.setText(resultSet.getString("session_date"));
                tstudentEmail.setText(resultSet.getString("start_time"));
                tstudentPhone.setText(resultSet.getString("end_time"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        choiceStudentId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery("select * from attendanceSessions where session_id = '"+choiceStudentId.getSelectedItem()+"'");
                    while (resultSet.next()) {
                        tstudentName.setText(resultSet.getString("course_id"));
                        tstudentLastName.setText(resultSet.getString("session_date"));
                        tstudentEmail.setText(resultSet.getString("start_time"));
                        tstudentPhone.setText(resultSet.getString("end_time"));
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


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img  = new JLabel(i3);
        img.setBounds(700,80,200,200);
        add(img);


        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image i22 = i11.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel image  = new JLabel(i33);
        image.setBounds(0,0,1200,630);
        add(image);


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
                String query = "delete from attendanceSessions where session_id = '"+choiceStudentId.getSelectedItem()+"'";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Deleted successfully", "Deleted",JOptionPane.INFORMATION_MESSAGE);
                setVisible(false);
                new DetailsRemoveDashboard();
            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new RemoveSession();
    }
}