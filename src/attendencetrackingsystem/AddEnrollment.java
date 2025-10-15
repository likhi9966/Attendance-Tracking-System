package attendencetrackingsystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddEnrollment extends JFrame implements ActionListener{
    JTextField tenrollmentId, tstudentId, tcourseId;
    JButton add,back;
    AddEnrollment(){
        getContentPane().setBackground(new Color(225,127,0));

        JLabel heading = new JLabel("Add Enrollment Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JLabel enrollmentId = new JLabel("Enrollment ID");
        enrollmentId.setBounds(50,150,150,30);
        enrollmentId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(enrollmentId);

        tenrollmentId = new JTextField();
        tenrollmentId.setBounds(220,150,150,30);
        tenrollmentId.setBackground(new Color(225,255,255));
        add(tenrollmentId);

        JLabel student_id = new JLabel("Student ID");
        student_id.setBounds(50,200,150,30);
        student_id.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(student_id);

        tstudentId = new JTextField();
        tstudentId.setBounds(220,200,150,30);
        tstudentId.setBackground(new Color(225,255,255));
        add(tstudentId);


        JLabel courseId = new JLabel("Course ID");
        courseId.setBounds(50,250,200,30);
        courseId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(courseId);

        tcourseId = new JTextField();
        tcourseId.setBounds(220,250,150,30);
        tcourseId.setBackground(new Color(225,225,225));
        add(tcourseId);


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
            String enrollment_id = tenrollmentId.getText();
            String student_id = tstudentId.getText();
            String course_id = tcourseId.getText();

            try{
                conn c = new conn();
                String query = "insert into enrollments values('"+enrollment_id+"','"+student_id+"','"+course_id+"')";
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
        new AddEnrollment();
    }
}