package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveCourse extends JFrame implements ActionListener {

    Choice choiceCourseId;
    JButton delete, back;
    RemoveCourse(){

        JLabel studentId = new JLabel("Course ID");
        studentId.setBounds(50,50,150,30);
        studentId.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentId);


        choiceCourseId = new Choice();
        choiceCourseId.setBounds(200,50,150,30);
        add(choiceCourseId);

        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from courses");
            while (resultSet.next()){
                choiceCourseId.add(resultSet.getString("course_id"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel studentName = new JLabel("Course Name");
        studentName.setBounds(50,100,150,30);
        studentName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentName);

        JLabel tstudentName = new JLabel();
        tstudentName.setBounds(250,100,150,30);
        add(tstudentName);

        JLabel studentLastName = new JLabel("Teacher ID");
        studentLastName.setBounds(50,150,150,30);
        studentLastName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(studentLastName);

        JLabel tstudentLastName = new JLabel();
        tstudentLastName.setBounds(250,150,150,30);
        add(tstudentLastName);

        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from courses where course_id = '"+choiceCourseId.getSelectedItem()+"'");
            while (resultSet.next()){
                tstudentName.setText(resultSet.getString("course_name"));
                tstudentLastName.setText(resultSet.getString("teacher_id"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        choiceCourseId.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery("select * from courses where course_id = '"+choiceCourseId.getSelectedItem()+"'");
                    while (resultSet.next()) {
                        tstudentName.setText(resultSet.getString("course_name"));
                        tstudentLastName.setText(resultSet.getString("teacher_id"));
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
                String query = "delete from courses where course_id = '"+choiceCourseId.getSelectedItem()+"'";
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
        new RemoveCourse();
    }
}