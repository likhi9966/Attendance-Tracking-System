package attendencetrackingsystem;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class View_Session extends JFrame implements ActionListener {
    JTable table;
    Choice choiceSTU;

    JButton searchbtn, back;
    View_Session(){
        getContentPane().setBackground(new Color(225,127,0));
        JLabel search = new JLabel("Search by Session Id");
        search.setBounds(20,20,150,20);
        add(search);

        choiceSTU = new Choice();
        choiceSTU.setBounds(180,20,150,20);
        add(choiceSTU);

        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from attendanceSessions");
            while (resultSet.next()){
                choiceSTU.add(resultSet.getString("session_id"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        table = new JTable();
        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from attendanceSessions");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        searchbtn = new JButton("Search");
        searchbtn.setBounds(20,70,80,20);
        searchbtn.addActionListener(this);
        add(searchbtn);

        back = new JButton("Back");
        back.setBounds(320,70,80,20);
        back.addActionListener(this);
        add(back);

        JScrollPane jp = new JScrollPane(table);
        jp.setBounds(0,100,900,600);
        add(jp);

        setSize(900,700);
        setLayout(null);
        setLocation(300,100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == searchbtn){
            String query = "select * from attendanceSessions where session_id='"+choiceSTU.getSelectedItem()+"'";
            try{
                conn c = new conn();
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new View_Session();
    }
}