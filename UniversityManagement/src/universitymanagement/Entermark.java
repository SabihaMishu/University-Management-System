
package universitymanagement;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;

public class Entermark extends JFrame implements ActionListener{
    
    Choice croll;
    JButton submit, cancel;
    JComboBox cbsem;
    JTextField tfsub1,tfsub2,tfsub3,tfsub4,tfsub5,tfmark1,tfmark2,tfmark3,tfmark4,tfmark5;

     Entermark() {
         
        setSize(750, 500);
        setLocation(350, 100);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("icon/ex.jpg"));  //Image
        Image i2 = ic.getImage().getScaledInstance(350, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(370, 50, 400, 400);
        add(image);
        
        JLabel heading = new JLabel("Enter Marks of Student");
        heading.setBounds(250,20,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,30));
        add(heading);
        
        JLabel rolln = new JLabel("Select ID No.");
        rolln.setBounds(30, 100, 120, 30);
        rolln.setFont(new Font("Serif",Font.PLAIN,15));
        add(rolln);
        
        croll = new Choice();
        croll.setBounds(160,105,150,40);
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
        
        JLabel lblsem = new JLabel("Select Semester");
        lblsem.setBounds(30, 130, 120, 30);
        lblsem.setFont(new Font("Serif",Font.PLAIN,15));
        add(lblsem);
        
        String semester[] = {"1st","2nd","3rd","4th","5th","6th","7th","8th"};
        cbsem = new JComboBox(semester);
        cbsem.setBounds(160,140, 150, 20);
        add(cbsem);
        
        JLabel lblsub= new JLabel("Enter Subject");
        lblsub.setBounds(40, 180, 120, 30);
        lblsub.setFont(new Font("Serif",Font.PLAIN,20));
        add(lblsub);
        
        JLabel lblmark = new JLabel("Enter Marks");
        lblmark.setBounds(200, 180, 120, 30);
        lblmark.setFont(new Font("Serif",Font.PLAIN,20));
        add(lblmark);
        
        tfsub1 = new JTextField();
        tfsub1.setBounds(30,220,150,17);
        add(tfsub1);
        
        tfsub2 = new JTextField();
        tfsub2.setBounds(30,250,150,17);
        add(tfsub2);
        
        tfsub3 = new JTextField();
        tfsub3.setBounds(30,280,150,17);
        add(tfsub3);
        
        tfsub4 = new JTextField();
        tfsub4.setBounds(30,310,150,17);
        add(tfsub4);
        
        tfsub5 = new JTextField();
        tfsub5.setBounds(30,340,150,17);
        add(tfsub5);
        
        tfmark1 = new JTextField();
        tfmark1.setBounds(180,220,150,17);
        add(tfmark1);
        
        tfmark2 = new JTextField();
        tfmark2.setBounds(180,250,150,17);
        add(tfmark2);
        
        tfmark3 = new JTextField();
        tfmark3.setBounds(180,280,150,17);
        add(tfmark3);
        
        tfmark4 = new JTextField();
        tfmark4.setBounds(180,310,150,17);
        add(tfmark4);
        
        tfmark5 = new JTextField();
        tfmark5.setBounds(180,340,150,17);
        add(tfmark5);
        
        
        submit = new JButton("Submit");
        submit.setBounds(70, 480, 100, 30);
        submit.setBackground(Color.black);
        submit.setForeground(Color.WHITE);
       // submit.addActionListener(this);
        submit.setFont(new Font("Tahoba",Font.BOLD,16));
        add (submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(500, 480, 100, 30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.WHITE);
       // cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoba",Font.BOLD,16));
        add (cancel);
       
         
         setVisible(true);
    }
     public void actionPerformed(ActionEvent ae){
         if(ae.getSource() == submit){
             try{
                 Conn c = new Conn();
                 String query1 = "insert into subject values('"+croll.getSelectedItem()+"','"+cbsem.getSelectedItem()+"','"+tfsub1.getText()+"','"+tfsub2.getText()+"','"+tfsub3.getText()+"','"+tfsub4.getText()+"','"+tfsub5.getText()+"')";
                 String query2 = "insert into marks values('"+croll.getSelectedItem()+"','"+cbsem.getSelectedItem()+"','"+tfmark1.getText()+"','"+tfmark2.getText()+"','"+tfmark3.getText()+"','"+tfmark4.getText()+"','"+tfmark5.getText()+"')";
                  c.s.executeQuery(query1);
                  c.s.executeQuery(query2);
                  JOptionPane.showMessageDialog(null, "Marks Inserted Successfully!");
             }catch(Exception e){
                 e.printStackTrace();  
             }
             
             
             
         }else{
             setVisible(false);
         }
     }

    
    public static void main(String[] args) {
        new Entermark();
    }
}
