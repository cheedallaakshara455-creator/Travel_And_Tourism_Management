/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUp extends JFrame implements ActionListener {
    JButton create,back;
    JTextField tfname,tfusername,tfpass,tfanswer;
    Choice security;
    SignUp(){
        setBounds(350,200,900,360);
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        JPanel p1=new JPanel();
        p1.setBackground(new Color(133,193,233));
        p1.setBounds(0,0,500,400);
        p1.setLayout(null);
        add(p1);
        
        JLabel lbusername=new JLabel("Username");
        lbusername.setFont(new Font("Tohama",Font.BOLD,14));
        lbusername.setBounds(50,20,125,25);
        p1.add(lbusername);
        
        tfusername=new JTextField();
        tfusername.setBounds(190,20,180,25);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfusername);
        
        JLabel lbname=new JLabel("Username");
        lbname.setFont(new Font("Tohama",Font.BOLD,14));
        lbname.setBounds(50,60,125,25);
        p1.add(lbname);
        
        tfname=new JTextField();
        tfname.setBounds(190,60,180,25);
        tfname.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfname);
        
        JLabel lbpass=new JLabel("Password");
        lbpass.setFont(new Font("Tohama",Font.BOLD,14));
        lbpass.setBounds(50,100,125,25);
        p1.add(lbpass);
        
         tfpass=new JTextField();
        tfpass.setBounds(190,100,180,25);
        tfpass.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfpass);
        
        JLabel lbsecurity=new JLabel("Securiy Question");
        lbsecurity.setFont(new Font("Tohama",Font.BOLD,14));
        lbsecurity.setBounds(50,140,125,25);
        p1.add(lbsecurity);
        
         security=new Choice();
        security.add("City were you born");
        security.add("Name of your first schol");
        security.add("Fav Marvel character");
        security.add("Your fav season");
        security.setBounds(190,140,180,25);
        p1.add(security);
        
        JLabel lbanswer=new JLabel("Answer");
        lbanswer.setFont(new Font("Tohama",Font.BOLD,14));
        lbanswer.setBounds(50,180,125,25);
        p1.add(lbanswer);
        
         tfanswer=new JTextField();
        tfanswer.setBounds(190,180,180,25);
        tfanswer.setBorder(BorderFactory.createEmptyBorder());
        p1.add(tfanswer);
        
         create=new JButton("Create");
        create.setBackground(Color.white);
        create.setForeground(new Color(133,193,233));
        create.setFont(new Font("Tohama",Font.BOLD,14));
        create.setBounds(80,250,100,30);
        create.addActionListener(this);
        p1.add(create);
        
         back=new JButton("Back");
        back.setBackground(Color.white);
        back.setForeground(new Color(133,193,233));
        back.setFont(new Font("Tohama",Font.BOLD,14));
        back.setBounds(250,250,100,30);
        back.addActionListener(this);
        p1.add(back);
        
         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/signup.png"));
        Image i2=i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(580,50,250,250);
        add(image);
        
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==create){
            String username=tfusername.getText();
            String name=tfname.getText();
            String password=tfpass.getText();
            String question=security.getSelectedItem();
            String answer=tfanswer.getText();
            String query="insert into account values('"+username+"','"+name+"','"+password+"','"+question+"','"+answer+"')";
            try{
              Conn c=new Conn();  
              c.s.executeUpdate(query);
              JOptionPane.showMessageDialog(null,"Account created succesfully");
              setVisible(false);
              new Login();
            }catch(Exception e){
                e.printStackTrace();
            }
            
            
        }else if(ae.getSource()==back){
            setVisible(false);
            new Login();
        }
    }
    public static void main(String[] args) {
        new SignUp();
    }
}
