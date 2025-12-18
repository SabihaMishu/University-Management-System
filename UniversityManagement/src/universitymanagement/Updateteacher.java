
package universitymanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Updateteacher extends JFrame implements ActionListener{
    
    JTextField tfprogram, tfaddress, tfphone, tfmail, tfcourse;
    JLabel empno;
    JButton update , cancel;
    Choice cemp;
    
    Updateteacher(){
        setSize(860, 600);
        setLocation(250, 50);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Teacher Details");
        heading.setBounds(300,20,500,50);
        heading.setFont(new Font("Serif",Font.ITALIC,30));
        add(heading);
        
        JLabel rolln = new JLabel("Select Emp No.");
        rolln.setBounds(30, 100, 120, 30);
        rolln.setFont(new Font("Serif",Font.PLAIN,15));
        add(rolln);
        
        cemp = new Choice();
        cemp.setBounds(190,105,150,40);
        add(cemp);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from teacher");
            while(rs.next()){
                cemp.add(rs.getString("empid"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30,130,100,50);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);
        
        JLabel lbname = new JLabel();
        lbname.setBounds(170, 140, 180, 30);
        lbname.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbname);
        
        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(450,130,150,50);
        lblfname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfname);
        
        JLabel lbfname = new JLabel();
        lbfname.setBounds(630, 140, 180, 30);
        lbfname.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbfname);
        
        JLabel lblemp = new JLabel("Emp Id. ");
        lblemp.setBounds(30,180,100,50);
        lblemp.setFont(new Font("Serif",Font.BOLD,20));
        add(lblemp);
        
        empno = new JLabel();
        empno.setBounds(160, 190, 120, 30);
        empno.setFont(new Font ("Serif", Font.BOLD,20));
        add(empno);
        
        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(450,180,150,50);
        lbldob.setFont(new Font("Serif",Font.BOLD,20));
        add(lbldob);
        
        JLabel lbdob = new JLabel();
        lbdob.setBounds(630, 190, 180, 30);
        lbdob.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbdob);
        
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(30,230,100,50);
        lbladdress.setFont(new Font("Serif",Font.BOLD,20));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(150, 240, 180, 30);
        add(tfaddress);
        
         JLabel lblphone = new JLabel("Phone No.");
        lblphone.setBounds(450,230,150,50);
        lblphone.setFont(new Font("Serif",Font.BOLD,20));
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 240, 180, 30);
        add(tfphone);
        
        JLabel lblmail = new JLabel("Email ID");
        lblmail.setBounds(30,280,100,50);
        lblmail.setFont(new Font("Serif",Font.BOLD,20));
        add(lblmail);
        tfmail = new JTextField();
        tfmail.setBounds(150, 290, 180, 30);
        add(tfmail);
        
        JLabel lblx = new JLabel("Class X ");
        lblx.setBounds(450,280,150,50);
        lblx.setFont(new Font("Serif",Font.BOLD,20));
        add(lblx);
        
        JLabel lbx = new JLabel();
        lbx.setBounds(630, 290, 180, 30);
        lbx.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbx);
        
        JLabel lblnid = new JLabel("NID No.");
        lblnid.setBounds(30,330,100,50);
        lblnid.setFont(new Font("Serif",Font.BOLD,20));
        add(lblnid);
        
        JLabel lbnid = new JLabel();
        lbnid.setBounds(160, 340, 180, 30);
        lbnid.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbnid);
        
        JLabel lblxi = new JLabel("Class XII`");
        lblxi.setBounds(450,330,150,50);
        lblxi.setFont(new Font("Serif",Font.BOLD,20));
        add(lblxi);
        
        JLabel lbxi = new JLabel();
        lbxi.setBounds(630, 340, 180, 30);
        lbxi.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbxi);
        
        JLabel lbldept = new JLabel("Dept ");
        lbldept.setBounds(30,380,100,50);
        lbldept.setFont(new Font("Serif",Font.BOLD,20));
        add(lbldept);
        
      
        tfprogram = new JTextField();
        tfprogram.setBounds(150, 390, 180, 30);
        add(tfprogram);
        
        JLabel lblqualify = new JLabel("Qualification ");
        lblqualify.setBounds(450,380,150,50);
        lblqualify.setFont(new Font("Serif",Font.BOLD,16));
        add(lblqualify);
        
        tfcourse = new JTextField();
        tfcourse.setBounds(600, 390, 180, 30);
        add(tfcourse);
    
        cemp.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent ie) {
                 try{
                    Conn c = new Conn();
                    String query = "Select * from teacher where empid = '"+cemp.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while(rs.next()){
                        lbname.setText(rs.getString("name"));
                        lbfname.setText(rs.getString("fname"));
                        lbdob.setText(rs.getString("dob"));
                        tfaddress.setText(rs.getString("address"));
                        tfphone.setText(rs.getString("phone"));
                        tfmail.setText(rs.getString("email"));
                        lbx.setText(rs.getString("classx"));
                        lbxi.setText(rs.getString("classxii"));
                        lbnid.setText(rs.getString("nid"));
                        empno.setText(rs.getString("empid"));
                        tfprogram.setText(rs.getString("dept"));
                        tfcourse.setText(rs.getString("qualify"));
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }

         }
        });
        update = new JButton("Update");
        update.setBounds(250, 480, 100, 30);
        update.setBackground(Color.black);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        update.setFont(new Font("Tahoba",Font.BOLD,16));
        add (update);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(500, 480, 100, 30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoba",Font.BOLD,16));
        add (cancel);
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        
        if (ae.getSource() == update){
            
           String empi = empno.getText();
           String address = tfaddress.getText();
           String phone = tfphone.getText();
           String email = tfmail.getText();
           String program = tfprogram.getText();
           String course = tfcourse.getText();
           
           try{
               String query = "update teacher set address ='"+address+"', phone='"+phone+"', email='"+email+"', dept ='"+program+"',qualify='"+course+"' where empid = '"+empi+"'";
          
               Conn con = new Conn();
               con.s.executeUpdate(query);
               
               JOptionPane.showMessageDialog(null,"Teacher Details Updated Successfully! ");
               setVisible(false);
           
           }catch (Exception e){
               e.printStackTrace();
           }
           
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Updateteacher();
    }
}