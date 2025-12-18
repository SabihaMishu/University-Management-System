
package universitymanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class StudentLeaveDetails extends JFrame implements ActionListener{
    Choice croll; 
    JTable table;
    JButton search, update, print;

    public StudentLeaveDetails() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel head = new JLabel("Student Leave Details");
        head.setBounds(200,10,500,50);
        head.setFont(new Font("Serif",Font.BOLD,23));
        add(head);
        
        JLabel heading = new JLabel("Search By ID No.");
        heading.setBounds(30, 90, 120, 30);
        add(heading);
        
        croll = new Choice();
        croll.setBounds(150,95,150,30);
        add(croll);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from student");
            while(rs.next()){
                croll.add(rs.getString("roll"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        table = new JTable();
        //table.setBounds(0, 250, 700, 500);
           
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from studentleave");
           table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        
        search = new JButton("Search");
        search.setBounds(70, 150, 80, 25);
        search.addActionListener(this);
        add(search);
           /*
        add = new JButton("Add");
        add.setBounds(170, 120, 80, 25);
        add.addActionListener(this);
        add(add);
        */
         update = new JButton("Update");
        update.setBounds(250, 150, 80, 25);
        update.addActionListener(this);
        add(update);
        
        print = new JButton("Print");
        print.setBounds(410, 150, 80, 25);
        print.addActionListener(this);
        add(print);
       
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 190, 590, 600);
        add(jsp);
             
        setSize(600,500);
        setLocation(320, 70);
        setVisible(true);
    
    }
     public void actionPerformed(ActionEvent ae){
         if (ae.getSource()== search){
             String query = "select * from studentleave where roll = '"+croll.getSelectedItem()+"'";
             try{
                 Conn c = new Conn();
                 ResultSet rs = c.s.executeQuery(query);
                 table.setModel(DbUtils.resultSetToTableModel(rs));
                 
             }catch(Exception e){
                 e.printStackTrace(); 
             }
             
         }
         else if (ae.getSource() == print){
             try{
                 table.print();
             }catch(Exception e){
                 e.printStackTrace();
             }
         }
         
         else if (ae.getSource() == update){
             setVisible(false);
             new Updatestudent();
         }
         else{
             setVisible(false); 
         }
     }

    public static void main(String[] args) {
        new StudentLeaveDetails();
    }
}
