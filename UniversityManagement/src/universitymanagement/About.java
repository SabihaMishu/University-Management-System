
package universitymanagement;

import java.awt.*;
import javax.swing.*;

public class About extends JFrame{

    public About() {
        setSize(600,400);
        setLocation(400,150);
        getContentPane().setBackground(Color.WHITE);
        
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("icon/abo.jpg"));  //Image
        Image i2 = ic.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(360, 10, 150, 150);
        add(image);
        
        JLabel heading = new JLabel("<html> University <br/>Management System</html>");
        heading.setBounds(40,20,500,120);
        heading.setFont(new Font("Serif",Font.BOLD,30));
        add(heading);
        
        JLabel name = new JLabel("Developed By:   Appocalypse");
        name.setBounds(100,160,500,120);
        name.setFont(new Font("Serif",Font.BOLD,20));
        add(name);
        
        JLabel id = new JLabel("ID :   21225103044");
        id.setBounds(130,190,500,120);
        id.setFont(new Font("Serif",Font.PLAIN,20));
        add(id);
        JLabel id1 = new JLabel("ID :   21225103018");
        id1.setBounds(130,210,500,120);
        id1.setFont(new Font("Serif",Font.PLAIN,20));
        add(id1);
        JLabel id2 = new JLabel("ID :   21225103010");
        id2.setBounds(130,230,500,120);
        id2.setFont(new Font("Serif",Font.PLAIN,20));
        add(id2);
        
        JLabel contact = new JLabel("Contact : 01553430720");
        contact.setBounds(130,250,500,120);
        contact.setFont(new Font("Serif",Font.PLAIN,17));
        add(contact);
        
        JLabel mail = new JLabel("Mail : 2122503044@cse.bubt.edu.bd");
        mail.setBounds(130,270,500,120);
        mail.setFont(new Font("Serif",Font.PLAIN,17));
        add(mail);
       
        setLayout(null);
        
        
        setVisible(true);
    }

    
    public static void main(String[] args) {
        new About();
    }
    
}
