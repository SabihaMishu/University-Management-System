
package universitymanagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Project extends JFrame implements ActionListener{
    
    
    Project(){
        setSize(1500, 800);
        
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("icon/project.jpg"));  //Image
        Image i2 = ic.getImage().getScaledInstance(1490, 680, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(330, 20, 150, 150);
        add(image);
        
        //New Information
        JMenuBar mb = new JMenuBar();
        JMenu newInformation = new JMenu("New Information"); 
        newInformation.setForeground(Color.BLUE);
        mb.add(newInformation);
        
        JMenuItem facultyInfo = new JMenuItem("New Faculty Information");
        facultyInfo.setBackground(Color.WHITE);
        facultyInfo.addActionListener(this);
        newInformation.add(facultyInfo);
        
        JMenuItem studentInfo = new JMenuItem("New Student Information");
        studentInfo.setBackground(Color.WHITE);
        studentInfo.addActionListener(this);
        newInformation.add(studentInfo);
        
        //Details
        JMenu details = new JMenu("View Details");
       details.setForeground(Color.RED);
        mb.add(details);
        
        JMenuItem facultydetails = new JMenuItem("View Faculty Details");
        facultydetails.setBackground(Color.WHITE);
       facultydetails.addActionListener(this);
        details.add(facultydetails);
        
        JMenuItem studentdetails = new JMenuItem("View Student Details");
        studentdetails.setBackground(Color.WHITE);
        studentdetails.addActionListener(this);
        details.add(studentdetails);
        
         //leave
        JMenu leave = new JMenu("Apply for Leave");
        leave.setForeground(Color.BLUE);
        mb.add(leave);
        
        JMenuItem facultyleave = new JMenuItem("Faculty Leave");
        facultyleave.setBackground(Color.WHITE);
        facultyleave.addActionListener(this);
        leave.add(facultyleave);
        
        JMenuItem studentleave = new JMenuItem("Student Leave");
        studentleave.setBackground(Color.WHITE);
        studentleave.addActionListener(this);
        leave.add(studentleave);
        
        //leave Details
        JMenu leavedetails = new JMenu("Leave Details");
        leavedetails.setForeground(Color.RED);
        mb.add(leavedetails);
        
        JMenuItem facultyleavedt = new JMenuItem("Faculty Leave Details");
        facultyleavedt.setBackground(Color.WHITE);
        facultyleavedt.addActionListener(this);
        leavedetails.add(facultyleavedt);
        
        JMenuItem studentleavedt = new JMenuItem("Student Leave Details");
        studentleavedt.setBackground(Color.WHITE);
        studentleavedt.addActionListener(this);
        leavedetails.add(studentleavedt);
        
        //Exam
       /* JMenu Exam = new JMenu("Examination");
        Exam.setForeground(Color.BLUE);
        mb.add(Exam);
        
        JMenuItem Examdetails = new JMenuItem("Examination Results");
        Examdetails.setBackground(Color.WHITE);
       //  ex.addActionListener(this);
        Exam.add(Examdetails);
        
        JMenuItem entermarks = new JMenuItem("Enter Marks");
        entermarks.setBackground(Color.WHITE);
        // ex.addActionListener(this);
        Exam.add(entermarks); */
        
        //Update Info
        JMenu updateinfo = new JMenu("Update Details");
        updateinfo.setForeground(Color.blue);
        mb.add(updateinfo);
        
        JMenuItem updatefacultyinfo = new JMenuItem("Update Faculty Details");
        updatefacultyinfo.setBackground(Color.WHITE);
        updatefacultyinfo.addActionListener(this);
        updateinfo.add(updatefacultyinfo);
        
        JMenuItem updatestudentinfo = new JMenuItem("Update Student Details");
        updatestudentinfo.setBackground(Color.WHITE);
        updatestudentinfo.addActionListener(this);
        updateinfo.add(updatestudentinfo);
        
         //fee
        JMenu fee= new JMenu("Fee Details ");
        fee.setForeground(Color.red);
        mb.add(fee);
        
        JMenuItem Studentfee = new JMenuItem("Fees Structure");
        Studentfee.setBackground(Color.WHITE);
        Studentfee.addActionListener(this);
        fee.add(Studentfee);
        
        JMenuItem feeform = new JMenuItem("Fee Form");
        feeform.setBackground(Color.WHITE);
        feeform.addActionListener(this);
        fee.add(feeform);
        
         //Utility
        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.blue);
        mb.add(utility);
        
        JMenuItem Notepad = new JMenuItem("Notepad");
        Notepad.setBackground(Color.WHITE);
        Notepad.addActionListener(this);
        utility.add(Notepad);
        
        JMenuItem calculator = new JMenuItem("Calculator");
        calculator.setBackground(Color.WHITE);
        calculator.addActionListener(this);
        utility.add(calculator);
        
        
            //about
        JMenu about = new JMenu("About ");
        about.setForeground(Color.red);
        mb.add(about);
        
        JMenuItem ab = new JMenuItem("About ");
        ab.setBackground(Color.WHITE);
        ab.addActionListener(this);
        about.add(ab);
        
           //exit
        JMenu exit = new JMenu("Exit");
        exit.setForeground(Color.blue);
        mb.add(exit);
        
        JMenuItem ex = new JMenuItem("Log Out");
        ex.setBackground(Color.WHITE);
        ex.addActionListener(this);
        exit.add(ex);
        
       
        
        setJMenuBar(mb);
      
        
        setVisible(true);     
    }
    public void actionPerformed(ActionEvent ae){
        String msg = ae.getActionCommand();
        if (msg.equals("Log Out")){
            setVisible(false);
        }   
        else if (msg.equals("Calculator")){
            try{
               Runtime.getRuntime().exec("calc.exe");
            }catch(Exception e){         
        }
    }
          else if (msg.equals("Notepad")){
            try{
               Runtime.getRuntime().exec("notepad.exe");
            }catch(Exception e){
        }
    }     else if(msg.equals("New Faculty Information")){
             new AddTeacher();
             }
          else if(msg.equals("New Student Information")){
             new AddStudents();
             }
          else if(msg.equals("View Faculty Details")){
             new Teacherdetails();
             }
          
        else if(msg.equals("View Student Details")){
             new Studentdetails();
             }
        else if(msg.equals("Student Leave")){
             new Studentleave();
             }
        else if(msg.equals("Faculty Leave")){
             new Teacherleave();
             }
          else if(msg.equals("Student Leave Details")){
             new StudentLeaveDetails();
             }
        else if(msg.equals("Faculty Leave Details")){
             new Teacherleavedetails();
             }
        else if(msg.equals("Update Faculty Details")){
             new Updateteacher();
             }
        else if(msg.equals("Update Student Details")){
             new Updatestudent();
             }
        else if(msg.equals("Fees Structure")){
             new Feestructure();
             }
        else if(msg.equals("About ")){
             new About();
             }
        else if(msg.equals("Fee Form")){
             new Feeform();
             }
       
    }
    public static void main(String[] args){
        new Project();
    }
}
