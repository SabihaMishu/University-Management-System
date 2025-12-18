
package universitymanagement;

import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener{
    JButton login,cancel;
    JTextField tfusername,tfpass;
    
    public Login() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout (null); 
        //User Name
        JLabel lblusername = new JLabel("User Name : ");
        add(lblusername);
        
        lblusername.setBounds (40, 20, 100, 30);
        add (lblusername);
        tfusername = new JTextField(); 
        tfusername.setBounds (130, 20, 150, 30);
        add (tfusername);
        
        //Password
        JLabel lblpass = new JLabel("Password : ");
        add(lblpass);
        lblpass.setBounds (40, 70, 100, 30);
        add (lblpass);
        tfpass = new JPasswordField(); 
        tfpass.setBounds (130, 70, 150, 30);
        add (tfpass);
        //login button
        login = new JButton("Login");
        login.setBounds(60, 160, 100, 30);
        login.setBackground(Color.black);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        login.setFont(new Font("Tahoba",Font.BOLD,16));
        add (login);
        
        //cancel button
        cancel = new JButton("Cancel");
        cancel.setBounds(200, 160, 100, 30);
        cancel.setBackground(Color.RED);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoba",Font.BOLD,16));
        add (cancel);
        
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));  //Image
        Image i2 = ic.getImage().getScaledInstance(160, 160, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(330, 20, 150, 150);
        add(image);

        setLocation(400,200);
        setSize( 500, 300);
        setVisible(true);
        
        
    }
    public  void actionPerformed(ActionEvent ae)  {
        if(ae.getSource() == login){
            String username = tfusername.getText();
            String password = tfpass.getText();
            String query = "select * from login where username ='"+username+"' and password ='"+password+"'"; 
            
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Project();
                }
                else{
                    JOptionPane.showMessageDialog(null," Invalid Username or Password !");
                    setVisible(false);
                }
              c.s.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        else if(ae.getSource() == cancel){
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
   
}
