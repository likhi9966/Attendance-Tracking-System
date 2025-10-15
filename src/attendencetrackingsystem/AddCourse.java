package attendencetrackingsystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddCourse extends JFrame implements ActionListener{
    JTextField tcourseId,tcourseName, tteacherId;
    JButton add,back;
    AddCourse(){
        getContentPane().setBackground(new Color(225,127,0));

        JLabel heading = new JLabel("Add Course Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JLabel courseId = new JLabel("Course ID");
        courseId.setBounds(50,150,150,30);
        courseId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(courseId);

        tcourseId = new JTextField();
        tcourseId.setBounds(220,150,150,30);
        tcourseId.setBackground(new Color(225,255,255));
        add(tcourseId);

        JLabel courseName = new JLabel("Course Name");
        courseName.setBounds(50,200,150,30);
        courseName.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(courseName);

        tcourseName = new JTextField();
        tcourseName.setBounds(220,200,150,30);
        tcourseName.setBackground(new Color(225,255,255));
        add(tcourseName);

        JLabel instructor = new JLabel("Teacher ID");
        instructor.setBounds(50,250,180,30);
        instructor.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(instructor);

        tteacherId = new JTextField();
        tteacherId.setBounds(220,250,150,30);
        tteacherId.setBackground(new Color(225,255,255));
        add(tteacherId);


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
            String courseId = tcourseId.getText();
            String courseName = tcourseName.getText();
            String teacher_id = tteacherId.getText();

            try{
                conn c = new conn();
                String query = "insert into courses values('"+courseId+"','"+courseName+"','"+teacher_id+"')";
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
        new AddCourse();
    }
}