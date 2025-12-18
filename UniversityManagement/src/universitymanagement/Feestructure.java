
package universitymanagement;

import java.sql.*;
import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;

public class Feestructure extends JFrame {

    public Feestructure() {
        setSize(950, 600);
        setLocation(250, 50);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        
        JLabel heading = new JLabel("Fees Structure");
        heading.setBounds(330,30,500,50);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        add(heading);
        
        JTable table = new JTable();
        
        try{
            Conn c = new Conn();
            ResultSet rs =c.s.executeQuery("select * from fee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        
        
        
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(5,130,930,590);
       // jsp.setFont(new Font("Serif",Font.PLAIN,10));
        add(jsp);
        
        
        
        
        
        
        
        setVisible(true);
    }
    
    
    public static void main(String[] args) {
        
        new Feestructure();
    }
    
    
    
    
}
