
package bank.managemetsystem;


import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame  {
    
 MiniStatement(String pinnumber){
   setTitle("MINI STATEMENT");
   setLayout(null);
   
   JLabel mini = new JLabel();
   mini.setBounds(20,140,400,200);
   add(mini);
   
   JLabel bank = new JLabel("BANK OF BHAROSA");
   bank.setBounds(150,20,300,20);
   add(bank);
   
   JLabel card = new JLabel();
   card.setBounds(20,80,300,20);
   add(card);
   
   
   JLabel Balance = new JLabel();
   Balance.setBounds(20,400,300,20);
   add(Balance);
   
   
   try{
   conn conn = new conn();
   ResultSet rs = conn.s.executeQuery("select * from login where pin = '"+pinnumber+"'  ");
     // ResultSet rs = conn.s.executeQuery("select * from login where pin = '5151'  ");
   while(rs.next()){
   
       card.setText("Card Number : "+rs.getString("cardnumber").substring(0,4)+"XXXXXXXX"+rs.getString("cardnumber").substring(12));//used to put vlaues in textfield
   
   }
   
   
   
   }
   catch(Exception e){
   System.out.println(e);
   }
   try{
       conn conn = new conn();
       
      
       
       ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"' ORDER BY date DESC LIMIT 5");
     
       while(rs.next()){
       mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
      
       }
       rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
int bal = 0;
while(rs.next()){
    if(rs.getString("type").equals("Deposit")){
        bal += Integer.parseInt(rs.getString("amount"));
    } else {
        bal -= Integer.parseInt(rs.getString("amount"));
    }
}
       Balance.setText("your current account balance is Rs :"+bal);
   }catch(Exception e){
   System.out.println(e);
   }
   
   
   
   setSize(400,600);
   setLocation(20,20);
   getContentPane().setBackground(Color.white);
   
   setVisible(true);
 }
   
    public static void main(String args[]) {
       new MiniStatement("");
    }
}
