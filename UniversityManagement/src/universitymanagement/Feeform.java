
package universitymanagement;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;


public class Feeform extends JFrame implements ActionListener {
    
    Choice croll;
    JLabel  lbtotal, lbprogram;
    JComboBox  cbsem,cbcourse;
    JButton update, pay, back;
    
    Feeform(){
        setSize(720, 460);
        setLocation(250, 150);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("icon/fee.jpg"));  //Image
        Image i2 = ic.getImage().getScaledInstance(500, 400, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(405, 70, 300, 280);
        add(image);
        
         JLabel rolln = new JLabel("Select By ID No.");
        rolln.setBounds(30, 50, 120, 30);
        rolln.setFont(new Font("Serif",Font.PLAIN,16));
        add(rolln);
        
        croll = new Choice();
        croll.setBounds(190,55,150,40);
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
        lblname.setBounds(30,80,100,50);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);
        
       
        JLabel lbname = new JLabel();
        lbname.setBounds(180, 90, 180, 30);
        lbname.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbname);
       
        
        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(30,110,150,50);
        lblfname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfname);
          
        JLabel lbfname = new JLabel();
        lbfname.setBounds(180, 120, 180, 30);
        lbfname.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbfname);
        
        JLabel lblprog = new JLabel("Program");
        lblprog.setBounds(30,140,150,50);
        lblprog.setFont(new Font("Serif",Font.BOLD,20));
        add(lblprog);
          
        lbprogram = new JLabel();
        lbprogram.setBounds(180, 150, 180, 30);
        lbprogram.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbprogram);
        
        JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(30,176,150,50);
        lblcourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblcourse);
       
        String course[] = {"CSE","Civil","EEE","Textile","Management", "Mathematics", "Law & Justice","English", "Economics", "Accounting","Finance"};
        cbcourse = new JComboBox(course);
        cbcourse.setBounds(180, 190, 180, 20);
        add(cbcourse);
       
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
                        lbprogram.setText(rs.getString("program"));
                     //   cbcourse.setText(rs.getString("course"));
                       
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }

        }
        });
        
        JLabel lblsem = new JLabel("Semester ");
        lblsem.setBounds(30,205,150,50);
        lblsem.setFont(new Font("Serif",Font.BOLD,20));
        add(lblsem);
        
        String semester[] = {"semester1","semester2","semester3","semester4","semester5","semester6","semester7","semester8"};
        cbsem = new JComboBox(semester);
        cbsem.setBounds(180, 225, 180, 20);
        add(cbsem);
        
        JLabel lbltotal = new JLabel("Total");
        lbltotal.setBounds(30,240,150,50);
        lbltotal.setFont(new Font("Serif",Font.BOLD,20));
        add(lbltotal);
          
        lbtotal = new JLabel();
        lbtotal.setBounds(180, 250, 180, 30);
        lbtotal.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbtotal);
        
        /* JLabel lbldue = new JLabel("Due");
        lbldue.setBounds(30,270,150,50);
        lbldue.setFont(new Font("Serif",Font.BOLD,20));
        add(lbldue);
          
        lbdue = new JLabel();
        lbdue.setBounds(180, 280, 180, 30);
        lbdue.setFont(new Font("Serif",Font.PLAIN,20));
        add(lbdue);*/
     
        update = new JButton("Update");
        update.setBounds(40, 350, 100, 30);
        update.setBackground(Color.black);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        update.setFont(new Font("Tahoba",Font.BOLD,16));
        add (update);
        
        pay = new JButton("Pay");
        pay.setBounds(170, 350, 90, 30);
        pay.setBackground(Color.black);
        pay.setForeground(Color.WHITE);
        pay.addActionListener(this);
        pay.setFont(new Font("Tahoba",Font.BOLD,16));
        add (pay);
        
        back = new JButton("Back");
        back.setBounds(290, 350, 100, 30);
        back.setBackground(Color.black);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setFont(new Font("Tahoba",Font.BOLD,16));
        add (back);
        
        setVisible(true);
    }
        public void actionPerformed(ActionEvent ae){
        
        if (ae.getSource()== update){
             String course = (String)cbcourse.getSelectedItem();
             String semester = (String) cbsem.getSelectedItem();
             
             try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from fee where course= '"+course+"'");
                
                while(rs.next()){
                    lbtotal.setText(rs.getString(semester));
                }
    
            }catch(Exception e){
                e.printStackTrace();
                }
            
            
        } else if(ae.getSource() == pay){
            String roll = croll.getSelectedItem();
            String course = (String)cbcourse.getSelectedItem();
            String semester = (String) cbsem.getSelectedItem();
            String program = lbprogram.getText();
            String total = lbtotal.getText();
             
              try{
                Conn c = new Conn();
                String query = "insert into payfee values('"+roll+"','"+program+"','"+course+"','"+semester+"','"+total+"')";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"Fee Paid Successfully!");

                  setVisible(false);
                
            }catch(Exception e){
                e.printStackTrace();
                }
            
            
        }else{
            setVisible(false);
        }
    }

    
    public static void main(String[] args) {
        new Feeform();
    }
    
}
