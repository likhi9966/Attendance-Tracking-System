package attendencetrackingsystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddSession extends JFrame implements ActionListener{
    JTextField tsessionId,tcourseId, tdate, tstartTime, tendTime;
    JButton add,back;
    AddSession(){
        getContentPane().setBackground(new Color(225,127,0));

        JLabel heading = new JLabel("Add Session Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JLabel sessionId = new JLabel("Session ID");
        sessionId.setBounds(50,150,150,30);
        sessionId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(sessionId);

        tsessionId = new JTextField();
        tsessionId.setBounds(220,150,150,30);
        tsessionId.setBackground(new Color(225,255,255));
        add(tsessionId);

        JLabel courseId = new JLabel("Course ID");
        courseId.setBounds(50,200,150,30);
        courseId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(courseId);

        tcourseId = new JTextField();
        tcourseId.setBounds(220,200,150,30);
        tcourseId.setBackground(new Color(225,255,255));
        add(tcourseId);

        JLabel date = new JLabel("Date");
        date.setBounds(50,250,180,30);
        date.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(date);

        tdate = new JTextField();
        tdate.setBounds(220,250,150,30);
        tdate.setBackground(new Color(225,255,255));
        add(tdate);

        JLabel startTime = new JLabel("Start Time");
        startTime.setBounds(50,300,180,30);
        startTime.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(startTime);

        tstartTime = new JTextField();
        tstartTime.setBounds(220,300,150,30);
        tstartTime.setBackground(new Color(225,255,255));
        add(tstartTime);

        JLabel endTime = new JLabel("End Time");
        endTime.setBounds(50,350,180,30);
        endTime.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(endTime);

        tendTime = new JTextField();
        tendTime.setBounds(220,350,150,30);
        tendTime.setBackground(new Color(225,255,255));
        add(tendTime);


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
            String session_id = tsessionId.getText();
            String course_id = tcourseId.getText();
            String session_date = tdate.getText();
            String start_time = tstartTime.getText();
            String end_time = tendTime.getText();

            try{
                conn c = new conn();
                String query = "insert into attendanceSessions values('"+session_id+"','"+course_id+"','"+session_date+"','"+start_time+"','"+end_time+"')";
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
        new AddSession();
    }
}