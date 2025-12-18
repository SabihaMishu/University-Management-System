
package universitymanagement;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class Teacherleave extends JFrame implements ActionListener{
    Choice lblid, ctime;
    JDateChooser dcdate;
    JButton submit,cancel;

    public Teacherleave(){
        
        setSize(550,500);
        setLocation(450, 100);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel head = new JLabel("Apply Leave (Faculty)");
        head.setBounds(160,10,500,50);
        head.setFont(new Font("Serif",Font.BOLD,25));
        add(head);
        
        JLabel heading = new JLabel("Search By ID ");
        heading.setBounds(50, 100, 140, 40);
        heading.setFont(new Font("Tahoma",Font.BOLD,15));
        add(heading);
        
        lblid = new Choice();
        lblid.setBounds(230,110,180,40);
        add(lblid);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from teacher");
            while(rs.next()){
                lblid.add(rs.getString("empid"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(50,165,150,30);
        lbldate.setFont(new Font("Tahoma",Font.BOLD,17));
        add(lbldate);
        dcdate = new JDateChooser();
        dcdate.setBounds(230, 170, 180, 35);
        add(dcdate);
        
        JLabel lbltime = new JLabel("Time Duration");
        lbltime.setBounds(50, 230, 140, 40);
        lbltime.setFont(new Font("Tahoma",Font.BOLD,17));
        add(lbltime);
        
        ctime = new Choice();
        ctime.setBounds(230,240,180,40);
        ctime.add("1 days");
        ctime.add("3 days");
        ctime.add("7 days");
        ctime.add("15 days");
        ctime.add("30 days");
        add(ctime);
        
          
        submit = new JButton("Submit");
        submit.setBounds(110,350,100, 30);
        submit.setBackground(Color.black);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoba",Font.BOLD,15));
        add (submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(320, 350, 100, 30);
        cancel.setBackground(Color.RED);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoba",Font.BOLD,15));
        add (cancel);
        setVisible(true);
        
    }
     public void actionPerformed(ActionEvent ae){
         if(ae.getSource() == submit){
             String emid = lblid.getSelectedItem();
             String date = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
             String duration = ctime.getSelectedItem();
             
              String query = "insert into teacherleave values ('"+emid+"','"+date+"','"+duration+"')"; 
              
            try{
              
               Conn c = new Conn();
               c.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null,"Leave Confirmed! ");
               setVisible(false);
               
           }catch (Exception e){
               e.printStackTrace();
           }
             
         }
         else{
             setVisible(false);
         }
     }

    public static void main(String[] args) {
        new Teacherleave();
    }
 
}
