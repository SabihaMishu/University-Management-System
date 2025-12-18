
package universitymanagement;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Updatestudent extends JFrame implements ActionListener{
    
    JTextField tfprogram, tfaddress, tfphone, tfmail, tfcourse ;//tfname,tffname, tfxi,tfx,tfdob,tfnid;
    JLabel rollno;
    JButton update , cancel;
    Choice croll;
    
    Updatestudent(){
        setSize(860, 600);
        setLocation(250, 50);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(300,20,500,50);
        heading.setFont(new Font("Serif",Font.ITALIC,30));
        add(heading);
        
        JLabel rolln = new JLabel("Select By ID No.");
        rolln.setBounds(30, 100, 120, 30);
        rolln.setFont(new Font("Serif",Font.PLAIN,15));
        add(rolln);
        
        croll = new Choice();
        croll.setBounds(190,105,150,40);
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
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30,130,100,50);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);
        
        /* tfname = new JTextField();
        tfname.setBounds(140, 140, 180, 30);
        add(tfname);*/
        JLabel lbname = new JLabel();
        lbname.setBounds(170, 140, 180, 30);
        lbname.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbname);
       
        
        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(450,130,150,50);
        lblfname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfname);
        
          /* tffname = new JTextField();
        tffname.setBounds(630, 140, 180, 30);
        add(tffname); */
          
        JLabel lbfname = new JLabel();
        lbfname.setBounds(630, 140, 180, 30);
        lbfname.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbfname);
       
        JLabel lblroll = new JLabel("Roll No.");
        lblroll.setBounds(30,180,100,50);
        lblroll.setFont(new Font("Serif",Font.BOLD,20));
        add(lblroll);
        
        rollno = new JLabel();
        rollno.setBounds(160, 190, 120, 30);
        rollno.setFont(new Font ("Serif", Font.BOLD,20));
        add(rollno);
        
        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(450,180,150,50);
        lbldob.setFont(new Font("Serif",Font.BOLD,20));
        add(lbldob);
        
         /* tfdob = new JTextField();
        tfdob.setBounds(630, 190, 180, 30);
        add(tfdob);*/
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
        
        /* tfx = new JTextField();
        tfx.setBounds(630, 290, 180, 30);
        add(tfx);*/
        
        JLabel lbx = new JLabel();
        lbx.setBounds(630, 290, 180, 30);
        lbx.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbx);
        
        JLabel lblnid = new JLabel("NID No.");
        lblnid.setBounds(30,330,100,50);
        lblnid.setFont(new Font("Serif",Font.BOLD,20));
        add(lblnid);
        
         /*  tfnid = new JTextField();
        tfnid.setBounds(150, 340, 180, 30);
        add(tfnid);*/
         
        JLabel lbnid = new JLabel();
        lbnid.setBounds(160, 340, 180, 30);
        lbnid.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbnid);
        
        JLabel lblxi = new JLabel("Class XII");
        lblxi.setBounds(450,330,150,50);
        lblxi.setFont(new Font("Serif",Font.BOLD,20));
        add(lblxi);
        
         /*tfxi = new JTextField();
        tfxi.setBounds(630, 340, 180, 30);
        add(tfxi);*/
        JLabel lbxi = new JLabel();
        lbxi.setBounds(630, 340, 180, 30);
        lbxi.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbxi);
        
        JLabel lblprogram = new JLabel("Program ");
        lblprogram.setBounds(30,380,100,50);
        lblprogram.setFont(new Font("Serif",Font.BOLD,20));
        add(lblprogram);
        
      
        tfprogram = new JTextField();
        tfprogram.setBounds(150, 390, 180, 30);
        add(tfprogram);
        
        JLabel lblcourse = new JLabel("Course ");
        lblcourse.setBounds(450,380,150,50);
        lblcourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblcourse);
        
        tfcourse = new JTextField();
        tfcourse.setBounds(600, 390, 180, 30);
        add(tfcourse);
        
  
        croll.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent ie) {
                 try{
                    Conn c = new Conn();
                    String query = "Select * from student where roll = '"+croll.getSelectedItem()+"'";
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
                        rollno.setText(rs.getString("roll"));
                        tfprogram.setText(rs.getString("program"));
                        tfcourse.setText(rs.getString("course"));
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
            
           String roll = rollno.getText();
           String address = tfaddress.getText();
           String phone = tfphone.getText();
           String email = tfmail.getText();
           String program = tfprogram.getText();
           String course = tfcourse.getText();
           
          /* String name = tfname.getText();
           String faname = tffname.getText();
           String dob = tfdob.getText();
           String xi = tfxi.getText();
           String x = tfx.getText();
           String ni = tfnid.getText();*/
           
           
           try{
               String query = "update student set address ='"+address+"', phone='"+phone+"', email='"+email+"', program ='"+program+"',course='"+course+"'  where roll = '"+roll+"'";
          
               Conn con = new Conn();
               con.s.executeUpdate(query);
               
               JOptionPane.showMessageDialog(null,"Student Details Updated Successfully! ");
               setVisible(false);
           
           }catch (Exception e){
               e.printStackTrace();
           }
           
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Updatestudent();
    }
}