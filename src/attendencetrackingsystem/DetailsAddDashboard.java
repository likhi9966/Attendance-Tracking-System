package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DetailsAddDashboard extends JFrame {
    DetailsAddDashboard(){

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

        JButton addStudent = new JButton("Add Student");
        addStudent.setBounds(200,250,150,40);
        addStudent.setForeground(Color.WHITE);
        addStudent.setBackground(Color.black);
        addStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddStudent();
            }
        });
        img.add(addStudent);

        JButton addCourse = new  JButton("Add Course");
        addCourse.setBounds(200,350,150,40);
        addCourse.setForeground(Color.WHITE);
        addCourse.setBackground(Color.black);
        addCourse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddCourse();
            }
        });
        img.add(addCourse);

        JButton addTeacher = new  JButton("Add Teacher");
        addTeacher.setBounds(400,250,150,40);
        addTeacher.setForeground(Color.WHITE);
        addTeacher.setBackground(Color.black);
        addTeacher.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddTeacher();
            }
        });
        img.add(addTeacher);

        JButton addSessions = new  JButton("Add Sessions");
        addSessions.setBounds(400,350,150,40);
        addSessions.setForeground(Color.WHITE);
        addSessions.setBackground(Color.black);
        addSessions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddSession();
            }
        });
        img.add(addSessions);

        JButton addAttendance = new  JButton("Add Attendance");
        addAttendance.setBounds(600,250,150,40);
        addAttendance.setForeground(Color.WHITE);
        addAttendance.setBackground(Color.black);
        addAttendance.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddAttendance();
            }
        });
        img.add(addAttendance);

        JButton addEnrollments = new  JButton("Add Enrollments");
        addEnrollments.setBounds(600,350,150,40);
        addEnrollments.setForeground(Color.WHITE);
        addEnrollments.setBackground(Color.black);
        addEnrollments.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddEnrollment();
            }
        });
        img.add(addEnrollments);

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

        new DetailsAddDashboard();
    }
}