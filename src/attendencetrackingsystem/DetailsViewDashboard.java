package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DetailsViewDashboard extends JFrame {
    DetailsViewDashboard(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,1120,630);
        add(img);

        JLabel heading = new JLabel("Student Attendance Management");
        heading.setBounds(340,40,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        img.add(heading);

        JButton addStudent = new JButton("View Student");
        addStudent.setBounds(200,250,150,40);
        addStudent.setForeground(Color.WHITE);
        addStudent.setBackground(Color.black);
        addStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Student();
            }
        });
        img.add(addStudent);

        JButton addCourse = new  JButton("View Course");
        addCourse.setBounds(200,350,150,40);
        addCourse.setForeground(Color.WHITE);
        addCourse.setBackground(Color.black);
        addCourse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Course();
            }
        });
        img.add(addCourse);

        JButton addPayment = new  JButton("View Teacher");
        addPayment.setBounds(400,250,150,40);
        addPayment.setForeground(Color.WHITE);
        addPayment.setBackground(Color.black);
        addPayment.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Teacher();
            }
        });
        img.add(addPayment);

        JButton addFee = new  JButton("View Sessions");
        addFee.setBounds(400,350,150,40);
        addFee.setForeground(Color.WHITE);
        addFee.setBackground(Color.black);
        addFee.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Session();
            }
        });
        img.add(addFee);

        JButton addTransaction = new  JButton("View Attendance");
        addTransaction.setBounds(600,250,150,40);
        addTransaction.setForeground(Color.WHITE);
        addTransaction.setBackground(Color.black);
        addTransaction.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Attendance();
            }
        });
        img.add(addTransaction);

        JButton addFeeRecord = new  JButton("View Enrollments");
        addFeeRecord.setBounds(600,350,150,40);
        addFeeRecord.setForeground(Color.WHITE);
        addFeeRecord.setBackground(Color.black);
        addFeeRecord.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Enrollment();
            }
        });
        img.add(addFeeRecord);


        JButton back = new JButton("Back");
        back.setBounds(850,470,150,40);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.black);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Main_class();
                setVisible(false);
            }
        });
        img.add(back);

        setSize(1120,630);
        setLocation(250,100);
        setLayout(null);
        setVisible(true);

    }
    public static void main(String[] args) {

        new DetailsViewDashboard();
    }
}