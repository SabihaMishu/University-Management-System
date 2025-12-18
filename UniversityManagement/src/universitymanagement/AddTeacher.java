
package universitymanagement;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class AddTeacher extends JFrame implements ActionListener{
    
    JTextField tfname,tffname, tfaddress, tfphone, tfmail, tfx, tfnid, tfxi;
    JLabel empId;
    JDateChooser dcdob;
    JComboBox cbcourse, cbprogram;
    JButton submit , cancel;
    
    Random ran = new Random();
    long first8 = Math.abs((ran.nextLong()% 90000l) + 10000L);
    
    
    AddTeacher(){
        setSize(900, 600);
        setLocation(250, 50);
        setLayout(null);
        
        JLabel heading = new JLabel("New Faculty Details");
        heading.setBounds(300,20,500,50);
        heading.setFont(new Font("Serif",Font.BOLD,30));
        add(heading);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30,100,100,50);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);
        tfname = new JTextField();
        tfname.setBounds(150, 110, 180, 30);
        add(tfname);
        
        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(460,100,150,50);
        lblfname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfname);
        tffname = new JTextField();
        tffname.setBounds(610, 110, 180, 30);
        add(tffname);
        
        JLabel lblemp = new JLabel("Emp Id");
        lblemp.setBounds(30,150,100,50);
        lblemp.setFont(new Font("Serif",Font.BOLD,20));
        add(lblemp);
        empId = new JLabel("10"+first8);
        empId.setBounds(160, 160, 120, 30);
        empId.setFont(new Font ("Serif", Font.BOLD,20));
        add(empId);
        
        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(460,150,150,50);
        lbldob.setFont(new Font("Serif",Font.BOLD,20));
        add(lbldob);
        dcdob = new JDateChooser();
        dcdob.setBounds(610, 160, 180, 30);
        add(dcdob);
        
         JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(30,200,100,50);
        lbladdress.setFont(new Font("Serif",Font.BOLD,20));
        add(lbladdress);
        tfaddress = new JTextField();
        tfaddress.setBounds(150, 210, 180, 30);
        add(tfaddress);
        
         JLabel lblphone = new JLabel("Phone No.");
        lblphone.setBounds(460,200,150,50);
        lblphone.setFont(new Font("Serif",Font.BOLD,20));
        add(lblphone);
        tfphone = new JTextField();
        tfphone.setBounds(610, 210, 180, 30);
        add(tfphone);
        
        JLabel lblmail = new JLabel("Email ID");
        lblmail.setBounds(30,250,100,50);
        lblmail.setFont(new Font("Serif",Font.BOLD,20));
        add(lblmail);
        tfmail = new JTextField();
        tfmail.setBounds(150, 260, 180, 30);
        add(tfmail);
        
         JLabel lblx = new JLabel("Class X ");
        lblx.setBounds(460,250,150,50);
        lblx.setFont(new Font("Serif",Font.BOLD,20));
        add(lblx);
        tfx = new JTextField();
        tfx.setBounds(610, 260, 180, 30);
        add(tfx);
        
        JLabel lblnid = new JLabel("NID No.");
        lblnid.setBounds(30,300,100,50);
        lblnid.setFont(new Font("Serif",Font.BOLD,20));
        add(lblnid);
        tfnid = new JTextField();
        tfnid.setBounds(150, 310, 180, 30);
        add(tfnid);
        
        JLabel lblxi = new JLabel("Class XII");
        lblxi.setBounds(460,300,150,50);
        lblxi.setFont(new Font("Serif",Font.BOLD,20));
        add(lblxi);
        tfxi = new JTextField();
        tfxi.setBounds(610, 310, 180, 30);
        add(tfxi);
        
        JLabel lblprogram = new JLabel("Qulafication ");
        lblprogram.setBounds(30,350,100,50);
        lblprogram.setFont(new Font("Serif",Font.BOLD,17));
        add(lblprogram);
        
        String program[] = {"B.Sc","BBA","LL.B.","MBA","MA"};
        cbprogram = new JComboBox(program);
        cbprogram.setBounds(150, 360, 180, 30);
        add(cbprogram);
        
        JLabel lblcourse = new JLabel("Department ");
        lblcourse.setBounds(460,350,150,50);
        lblcourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblcourse);
        
        String course[] = {"CSE","Civil","EEE","Textile","Management", "Mathematics", "Law & Justice","English", "Economics", "Accounting","Finance"};
        cbcourse = new JComboBox(course);
        cbcourse.setBounds(610, 360, 180, 30);
        add(cbcourse);
        
        
        
        submit = new JButton("Submit");
        submit.setBounds(250, 450, 100, 30);
        submit.setBackground(Color.black);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoba",Font.BOLD,16));
        add (submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(500, 450, 100, 30);
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoba",Font.BOLD,16));
        add (cancel);
        
        setVisible(true);
        
        
        
        
    }
    public void actionPerformed(ActionEvent ae){
        
        if (ae.getSource() == submit){
            
           String name = tfname.getText();
           String fname = tffname.getText();
           String emp = empId.getText();
           String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
           String address = tfaddress.getText();
           String phone = tfphone.getText();
           String email = tfmail.getText();
           String x = tfx.getText();
           String nid = tfnid.getText();
           String xii = tfxi.getText();
           String program = (String) cbprogram.getSelectedItem();
           String course = (String) cbcourse.getSelectedItem();
           
           try{
               String query = "insert into teacher values ('"+name+"','"+fname+"','"+emp+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+nid+"','"+xii+"','"+program+"','"+course+"')";
          
               Conn con = new Conn();
               con.s.executeUpdate(query);
               
               JOptionPane.showMessageDialog(null,"Faculty Details Inserted Successfully! ");
               setVisible(false);
           
           
           }catch (Exception e){
               e.printStackTrace();
           }
           
        }else{
            setVisible(false);
        }
    }
    
    
    
    public static void main(String[] args) {
        new AddTeacher();
    }
}