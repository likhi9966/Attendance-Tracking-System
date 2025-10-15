package attendencetrackingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField tusername;
    JPasswordField tpassword;
    JButton login, back;

    Login(){

        JLabel heading = new JLabel("Login");
        heading.setBounds(250,10,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        heading.setForeground(Color.BLACK);
        add(heading);

        JLabel username = new JLabel("Username");
        Font usernameFont = username.getFont();
        username.setFont(new Font(usernameFont.getName(), Font.BOLD, 16));
        username.setBounds(90,80,100,30);
        username.setForeground(Color.BLACK);
        add(username);

        tusername = new JTextField();
        tusername.setBounds(200,80,200,30);
        add(tusername);

        JLabel password = new JLabel("Password");
        Font passwordFont = password.getFont();
        password.setFont(new Font(passwordFont.getName(), Font.BOLD, 16));
        password.setBounds(90,130,100,30);
        password.setForeground(Color.BLACK);
        add(password);

        tpassword = new JPasswordField();
        tpassword.setBounds(200,130,200,30);
        add(tpassword);

        login = new JButton("LOGIN");
        login.setBounds(230,190,130,30);
        login.setBackground(Color.black);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);

        setSize(600,300);
        setLocation(450,200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == login){
            String username = tusername.getText().trim(); // Trim to remove leading/trailing spaces
            String password = new String(tpassword.getPassword()).trim(); // Trim to remove leading/trailing spaces

            // Check if username and password fields are empty
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter username & password!");
                return; // Exit the method if fields are empty
            }
            try {
                String tusernameText = tusername.getText();
                String tpasswordText = tpassword.getText();

                conn conn = new conn();
                String query = "select * from login where username = '"+ username +"' and password = '"+password+"'";
                ResultSet resultSet = conn.statement.executeQuery(query);
                if (resultSet.next()){
                    if(username.equals("admin")){
                        setVisible(false);
                        new AdminDashboard();
                    }else  {
                        setVisible(false);
                        new Main_class();
                    }
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid username or password!");
                }

            }catch (Exception E){
                E.printStackTrace();
            }

        } else if (e.getSource() == back) {
            System.exit(90);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}