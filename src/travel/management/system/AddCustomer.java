
package travel.management.system;

 import javax.swing.*;
import java.awt.*;

public class AddCustomer extends JFrame{
    
    JLabel labelusername;
    JComboBox comboid;
       
    
    AddCustomer(){
        setBounds(450,200,850,550);
        setLayout(null);
        getContentPane().setBackground(Color.white);
        
        JLabel lbusername=new JLabel("Username");
        lbusername.setBounds(30,50,150,25);
        add(lbusername);
        
        labelusername=new JLabel();
        labelusername.setBounds(220,50,150,25);
        add(labelusername);
        
        JLabel lblid=new JLabel("ID");
        lblid.setBounds(30,50,150,25);
        add(lblid);
          
        comboid=new JComboBox(new String[] {"Passport","S"});
        
        
        
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new AddCustomer();
    }
    
}
