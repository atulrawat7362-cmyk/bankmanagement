package bank.managemetsystem;

import java.awt.Color;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import java.util.Date;
import java.sql.*;

public class Withdrawl extends JFrame implements ActionListener {

    JButton Withdraw, back;
    JTextField reqmoney;
    String pinnumber;

    Withdrawl(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setForeground(Color.WHITE);
        //text.setFont(new Font("System", Font.BOLD ,16));
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        reqmoney = new JTextField();
        reqmoney.setFont(new Font("Raleway", Font.BOLD, 22));
        reqmoney.setBounds(170, 350, 320, 25);
        image.add(reqmoney);

        Withdraw = new JButton("Withdraw");
        Withdraw.setBounds(355, 485, 150, 30);
        Withdraw.addActionListener(this);
        
        image.add(Withdraw);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
       
        image.add(back);

        setSize(900, 900);

        setLocation(300, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

//        if (ae.getSource() == Withdraw) {
//            
//            String number = amount.getText();
//            Date date = new Date();
//            if(number.equals("")){
//                JOptionPane.showMessageDialog(null,"Please enter the amount you want to withdraw");
//            }else{
//            try{  conn c = new conn();
//
//            // 1. Calculate balance
//            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
//            int balance = 0;
//            while (rs.next()) {
//                if (rs.getString("type").equals("Deposit")) {
//                    balance += Integer.parseInt(rs.getString("amount"));
//                } else {
//                    balance -= Integer.parseInt(rs.getString("amount"));
//                }
//            }
//
//            // 2. Check if balance is enough
//            int withdrawAmount = Integer.parseInt(number);
//            if (balance < withdrawAmount) {
//                JOptionPane.showMessageDialog(null, "Insufficient Balance");
//                return;
//            }
//
//            // 3. Proceed with withdrawal
//            String query = "insert into bank values('"+pinnumber+"','"+date+"','Withdraw','"+withdrawAmount+"')";
//            c.s.executeUpdate(query);
//            JOptionPane.showMessageDialog(null, "Rs " + number + " Withdrawn Successfully");
//
//            setVisible(false);
//            new Transaction(pinnumber).setVisible(true);
//            
//            
//            }catch(Exception e){
//            System.out.println(e);
//            }
//            } 




if (ae.getSource() == Withdraw) {
    String number = reqmoney.getText();
    int withdrawAmount = Integer.parseInt(number); 
    Date date = new Date();
    if (number.equals("")) {
        JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
    } else {
         //ae.getsource ek object return karta hai to ise jbutton me type cast krna padta hai
          conn c = new conn();
          try{
             ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
             int balance = 0;
             while(rs.next()){
                 if(rs.getString("type").equals("Deposit")){
                   balance += Integer.parseInt(rs.getString("amount"));
                 
                 }else{
                   balance -= Integer.parseInt(rs.getString("amount"));
                           
                 }
             
             }
             
             if( balance < Integer.parseInt(number)){
               JOptionPane.showMessageDialog(null, "Insufficient Balance");
               return;
             }
             
             String query=" insert into bank values('"+pinnumber+"','"+date+"','withdrawl','"+withdrawAmount+"')";
             c.s.executeUpdate(query);
             //c.c.commit();
             JOptionPane.showMessageDialog(null, "Rs"+withdrawAmount+"Debited successfully");
         
             
             setVisible(false);
          new Transaction(pinnumber).setVisible(true);




            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
//            conn c = new conn();
//
//            // 1. Calculate balance
//            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
//            int balance = 0;
//            while (rs.next()) {
//                if (rs.getString("type").equalsIgnoreCase("Deposit")) {
//                    balance += Integer.parseInt(rs.getString("amount"));
//                } else {
//                    balance -= Integer.parseInt(rs.getString("amount"));
//                }
//            }
//
//            // 2. Check if balance is enough
//            int withdrawAmount = Integer.parseInt(number);
//            if (balance < withdrawAmount) {
//                JOptionPane.showMessageDialog(null, "Insufficient Balance");
//                return;
//            }
//
//            // 3. Proceed with withdrawal (use 'Withdraw' not 'Withdrawl')
//            else{ String query = "insert into bank values('"+pinnumber+"','"+date+"','Withdrawl','"+withdrawAmount+"')";
//            c.s.executeUpdate(query);
//            JOptionPane.showMessageDialog(null, "Rs " + number + " Withdrawn Successfully");
//
//            setVisible(false);
//            new Transaction(pinnumber).setVisible(true);
//            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }

    public static void main(String args[]) {
        new Withdrawl("");
    }
}
