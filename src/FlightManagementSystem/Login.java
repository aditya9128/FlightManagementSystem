
package FlightManagementSystem;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.FileReader;
import java.io.IOException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Login extends JFrame implements ActionListener{
    
    static int user_access = -1;
    JLabel l1,l2,l3, l4;
    JButton b1,b2;
    JTextField t1;
    JPasswordField t2;
    JFrame f;
    
    Login()
    {
        f=new JFrame("User Login Page");
        f.setBackground(Color.WHITE);
        f.setLayout(null);
        f.setSize(580,350);
        
        l1= new JLabel();
        l1.setBounds(0,0,580,350);
        l1.setLayout(null);
        
        f.add(l1);
        
        l2 = new JLabel("Username");
        l2.setBounds(120,120,150,30);
        l2.setFont(new Font("Ariel",Font.BOLD,20));
        l1.add(l2);
        
                
        l3 = new JLabel("Password");
        l3.setBounds(120,170,150,30);
        l3.setFont(new Font("Ariel",Font.BOLD,20));
        l1.add(l3);

        l4 = new JLabel("User Login Page");
        l4.setForeground(Color.BLACK);
        l4.setBounds(190,30,500,50);
        l4.setFont(new Font("Ariel",Font.BOLD,25));
        l1.add(l4);
        
        t1 = new JTextField(20);
        t1.setBounds(320,120,150,30);
        l1.add(t1);
        
        t2 = new JPasswordField(20);
        t2.setBounds(320,170,150,30);
        l1.add(t2);
        
        b1 = new JButton("Login");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.white);
        b1.setBounds(120,220,150,40);
        b1.setFont(new Font("Ariel", Font.BOLD,20));
        l1.add(b1);
        
        b2 = new JButton("SignUp");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.white);
        b2.setBounds(320,220,150,40);
        b2.setFont(new Font("Ariel", Font.BOLD,20));
        l1.add(b2);
        
        f.setVisible(true);
        f.setSize(580,350);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        
    }
    
     public void actionPerformed(ActionEvent e)
     {
         if(e.getSource() == b1)
          { 
           String username = t1.getText();
           String password = t2.getText();
           
           boolean flag = false;
           
           JSONParser jsonparser = new JSONParser();
           
           try{
               JSONArray users = (JSONArray) jsonparser.parse(new FileReader("C:/Users/Aditya/OneDrive/Documents/NetBeansProjects/FlightManagementSystem/test/user_data.json"));
               
               for(int i=0; i<users.toArray().length; i++){
                   JSONObject user = (JSONObject) users.get(i);
                   if(username.equals(user.get("User ID")) && password.equals(user.get("Password"))){
                       user_access = i;
                       flag = true;
                       new User_Dashboard().setVisible(true);
                       f.setVisible(false);
                       
               }
           }
               
               if(flag == false){
                 JOptionPane.showMessageDialog(null, "Entered Username or Password is Invalid!!");
           }
           }
           catch(IOException | ParseException exe){
               
           }
           
}
         
          if(e.getSource() == b2)
          {
            new Signup_page().setVisible(true);
            f.setVisible(false);
          }
     }

     public static void main(String args[])
     {
        new Entry_person().setVisible(true);
     }
}

