package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame {
    Main_class(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,1120,630);
        add(img);

        JLabel heading = new JLabel("Student Attendance Management");
        heading.setBounds(340,40,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        heading.setForeground(Color.BLACK);
        img.add(heading);

        JButton opens = new JButton("Add Details");
        opens.setBounds(335,270,150,40);
        opens.setForeground(Color.WHITE);
        opens.setBackground(Color.black);
        opens.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new DetailsAddDashboard();
            }
        });
        img.add(opens);

        JButton openc = new JButton("Remove Details");
        openc.setBounds(565,270,150,40);
        openc.setForeground(Color.WHITE);
        openc.setBackground(Color.black);
        openc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new DetailsRemoveDashboard();
            }
        });
        img.add(openc);

        JButton openr = new JButton("View Details");
        openr.setBounds(440,370,150,40);
        openr.setForeground(Color.WHITE);
        openr.setBackground(Color.black);
        openr.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new DetailsViewDashboard();
            }
        });
        img.add(openr);

        JButton back = getjButton();
        img.add(back);

        setSize(1120,630);
        setLocation(250,100);
        setLayout(null);
        setVisible(true);

    }

    private JButton getjButton() {
        JButton back = new JButton("Logout");
        back.setBounds(900,140,150,40);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.black);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close the current window
                new Login(); // Open the login window
                JOptionPane.showMessageDialog(null, "Logout Successfully", "Logout", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        return back;
    }

    public static void main(String[] args) {
        new Main_class();
    }
}