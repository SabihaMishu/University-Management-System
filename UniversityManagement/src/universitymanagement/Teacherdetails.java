
package universitymanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class Teacherdetails extends JFrame implements ActionListener{
    Choice cId; 
    JTable table;
    JButton search,add, update, print,delete,cancel;

    public Teacherdetails() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel head = new JLabel("Teacher Details");
        head.setBounds(300,10,500,50);
        head.setFont(new Font("Serif",Font.BOLD,25));
        add(head);
        
        JLabel heading = new JLabel("Search By ID No.");
        heading.setBounds(30, 70, 120, 20);
        add(heading);
        
        cId = new Choice();
        cId.setBounds(150,70,150,20);
        add(cId);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from teacher");
            while(rs.next()){
                cId.add(rs.getString("empid"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        table = new JTable();
        //table.setBounds(0, 250, 700, 500);
           
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from teacher");
           table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch(Exception e){
            e.printStackTrace();
        }
        
        search = new JButton("Search");
        search.setBounds(50, 120, 80, 25);
        search.addActionListener(this);
        add(search);
        
         add = new JButton("Add");
        add.setBounds(170, 120, 80, 25);
        add.addActionListener(this);
        add(add);
        
         update = new JButton("Update");
        update.setBounds(290, 120, 80, 25);
        update.addActionListener(this);
        add(update);
        
         print = new JButton("Print");
        print.setBounds(410, 120, 80, 25);
        print.addActionListener(this);
        add(print);
        
        delete = new JButton("Delete");
        delete.setBounds(530, 120, 80, 25);
        delete.addActionListener(this);
        add(delete);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(650, 120, 80, 25);
        cancel.addActionListener(this);
        add(cancel);
        
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 170, 820, 600);
        add(jsp);
             
        setSize(830, 600);
        setLocation(250, 50);
        setVisible(true);
    
    }
     public void actionPerformed(ActionEvent ae){
         if (ae.getSource()== search){
             String query = "select * from teacher where empid = '"+cId.getSelectedItem()+"'";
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
         else if (ae.getSource() == add){
             setVisible(false);
             new  AddTeacher();
         }
         else if (ae.getSource() == update){
             setVisible(false);
            new Updateteacher();
         }
         else if (ae.getSource() == delete){
           String query1 = "delete from teacher where empid = '"+cId.getSelectedItem()+"'";
    try {
        Conn c = new Conn();
        int rowsAffected = c.s.executeUpdate(query1);
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(null, "Faculty Deleted Successfully!");
            String searchQuery = "select * from teacher";
            ResultSet rs = c.s.executeQuery(searchQuery);
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }
    }catch(Exception e){
        e.printStackTrace();
    }
         }
         else{
             setVisible(false); 
         }
     }
  
    
    public static void main(String[] args) {
        new Teacherdetails();
    }
}
