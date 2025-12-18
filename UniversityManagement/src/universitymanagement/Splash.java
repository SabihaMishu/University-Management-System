
package universitymanagement;

import javax.swing.*;
 //import java.awt.*;  // For Scaled Image

public class Splash extends JFrame implements Runnable{

    Thread t;

    Splash(){
        
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("icon/splash.jpeg"));  //Image
      
        JLabel image = new JLabel(ic);
        add(image);

       setVisible(true);
       t = new Thread(this);
       t.start();
        setLocation(350 , 150);
        setSize(600, 400);
      

    }
  public void run(){
        try{
         Thread.sleep(5000);
         setVisible(false);
         //New Page
         new Login();
        }catch(Exception e){}
}
 
    public static void main(String[] args) {
        new Splash();
}
}
