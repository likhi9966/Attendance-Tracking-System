package attendencetrackingsystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddAttendance extends JFrame implements ActionListener{
    JTextField tattendanceId,tsessionId, tstudentId;
    JButton add,back;
    JComboBox tstatus;
    AddAttendance(){
        getContentPane().setBackground(new Color(225,127,0));

        JLabel heading = new JLabel("Add Attendance Details");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        add(heading);

        JLabel attendance_id = new JLabel("Attendance ID");
        attendance_id.setBounds(50,150,150,30);
        attendance_id.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(attendance_id);

        tattendanceId = new JTextField();
        tattendanceId.setBounds(220,150,150,30);
        tattendanceId.setBackground(new Color(225,255,255));
        add(tattendanceId);

        JLabel sessionId = new JLabel("Session ID");
        sessionId.setBounds(50,200,150,30);
        sessionId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(sessionId);

        tsessionId = new JTextField();
        tsessionId.setBounds(220,200,150,30);
        tsessionId.setBackground(new Color(225,255,255));
        add(tsessionId);


        JLabel studentId = new JLabel("Student ID");
        studentId.setBounds(50,250,200,30);
        studentId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(studentId);

        tstudentId = new JTextField();
        tstudentId.setBounds(220,250,150,30);
        tstudentId.setBackground(new Color(225,225,225));
        add(tstudentId);


        JLabel status = new JLabel("Status");
        status.setBounds(50,300,200,30);
        status.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(status);

        String items[] = {"Present","Absent"};
        tstatus = new JComboBox(items);
        tstatus.setBounds(220,300,150,30);
        tstatus.setBackground(new Color(225,225,225));
        add(tstatus);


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
            String attendance_id = tattendanceId.getText();
            String session_id = tsessionId.getText();
            String student_id = tstudentId.getText();
            String status = (String) tstatus.getSelectedItem();

            try{
                conn c = new conn();
                String query = "insert into attendance values('"+attendance_id+"','"+session_id+"','"+student_id+"','"+status+"')";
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
        new AddAttendance();
    }
}