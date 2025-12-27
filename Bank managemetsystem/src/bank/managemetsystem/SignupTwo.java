
package bank.managemetsystem;


import javax.swing.*;
import java.awt.*;

import java.awt.event.*;


public class SignupTwo extends JFrame implements  ActionListener{
    
    
    JTextField  pan,aadhar;
    JButton next;
     
    JRadioButton syes,sno,eyes,eno;
    
    JComboBox religion,category,Occupation,education,income;
    
    String formno;
    
    
    
    SignupTwo(String formno){
        this.formno=formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM-PAGE 2");
        
       
        
        
          JLabel additionalDetails = new JLabel("page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
        
        
         JLabel name = new JLabel("Religion:");
        name.setFont(new Font("Raleway",Font.BOLD,20));
        name.setBounds(100,140,100,30);
        add(name);
        
        String ValReligion[]={"Hindu","Muslim","Christian","other"};
        religion = new JComboBox(ValReligion);
        
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        
        
   
        
         JLabel fname = new JLabel("Category:");
        fname.setFont(new Font("Raleway",Font.BOLD,20));
        fname.setBounds(100,190,200,30);
        add(fname);
        
         
       
        String ValCategory[] ={"General","OBC","SC","ST","Other"};
        category = new JComboBox(ValCategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
         add(category);
        
//      
        
         JLabel dob = new JLabel("Income:");
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);
        
        String incomecategory[] ={"Null","<1,50,000","< 2,50,000","< 5,00,000","upto 10,00,000"};
        income = new JComboBox(incomecategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
         add(income);
        
        
        
        
        
        JLabel gender = new JLabel("Educational");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,290,200,30);
        add(gender);
        
       
        
        
        JLabel email = new JLabel("Qualification:");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,315,200,30);
        add(email);
        
       
        
         String educationValue[] ={"Non-Graduation","Graduate","Post-graduate","Doctrate","Others"};
        education = new JComboBox(educationValue);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.WHITE);
         add(education);
        
        
        
        JLabel marital = new JLabel("Occupation");
        marital.setFont(new Font("Raleway",Font.BOLD,20));
        marital.setBounds(100,390,200,30);
        add(marital);
        
         String OccupationValue[] ={"Salaried","Self-Employed","Business","Student","Retired","Others"};
        Occupation = new JComboBox(OccupationValue);
        Occupation.setBounds(300,390,400,30);
        Occupation.setBackground(Color.WHITE);
         add(Occupation);
        
        
        
        
        
        
        
        
        JLabel address = new JLabel("PAN Number:");
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setBounds(100,440,200,30);
        add(address);
        
         pan = new JTextField();
        pan .setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);
        
        
        
          JLabel city = new JLabel("Aadhar Number:");
        city.setFont(new Font("Raleway",Font.BOLD,20));
        city.setBounds(100,490,200,30);
        add(city);
        
        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway",Font.BOLD,14));
        aadhar.setBounds(300,490,400,30);
        add(aadhar);
       
          JLabel State = new JLabel("Senior Citizen:");
        State.setFont(new Font("Raleway",Font.BOLD,20));
        State.setBounds(100,540,200,30);
        add(State);
        sno = new JRadioButton("no");
        sno.setBounds(300,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        syes = new JRadioButton("yes");
        syes.setBounds(450,540,100,30);
        syes.setBackground(Color.WHITE);
          add(syes);
          
        
          
          ButtonGroup martialgroup = new ButtonGroup();
          martialgroup.add(syes);
          martialgroup.add(sno);
          
        
      
        
        
         JLabel pincode = new JLabel("Existing Account");
        pincode .setFont(new Font("Raleway",Font.BOLD,20));
        pincode .setBounds(100,590,200,30);
        add(pincode );
        
        eno = new JRadioButton("no");
        eno.setBounds(300,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        eyes = new JRadioButton("yes");
        eyes.setBounds(450,590,100,30);
        eyes.setBackground(Color.WHITE);
          add(eyes);
          
        
          
          ButtonGroup emartialgroup = new ButtonGroup();
          emartialgroup.add(eyes);
          emartialgroup.add(eno);
        
      
        
        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620, 660, 80, 30);
        
        next.addActionListener(this);
        add(next);
        
        
        
        getContentPane().setBackground(Color.WHITE);
        
        
        
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
                
        
    }
    
    public void actionPerformed(ActionEvent ae){
       
        String sreligion = (String)religion.getSelectedItem();
        String scategory = (String)category.getSelectedItem();
        String sincome = (String)income.getSelectedItem();
        String seducation = (String)education.getSelectedItem();
        String  soccupation = (String)Occupation.getSelectedItem();
        
        
        
        
        
        
        String seniorcitizen = null;
        if(syes.isSelected()){
            seniorcitizen  = "Yes";
        }else if (sno.isSelected()){
            seniorcitizen  = "NO";
        }
       
        String existingaccount=null;
        if(eyes.isSelected()){
            existingaccount="Yes";
        }else if(eno.isSelected()){
        existingaccount = "No";
    }
        String span= pan.getText();
        String saadhar = aadhar.getText();
      
        
        try{
           
                conn c = new conn();
                String query ="insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
                c.s.executeUpdate(query);
            //signupthree object
            setVisible(false);
            new SignupThree(formno).setVisible(true);
    }catch(Exception e){
        System.out.println(e);
    }
    }
   
    public static void main(String args[]) {
        new SignupTwo("");
    }
}