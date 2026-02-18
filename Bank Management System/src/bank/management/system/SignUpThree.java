package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignUpThree extends JFrame  implements ActionListener{

    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit,cancel;
String formno;
    SignUpThree(String formno){
        this.formno=formno;
        // Main panel (your bg panel)
        JPanel bg = new JPanel();
        bg.setLayout(null);
        bg.setBackground(Color.WHITE);

        // IMPORTANT: total height of your content
        bg.setPreferredSize(new Dimension(850, 900));  
        // Your previous bg.setBounds(...) is removed because scroll uses preferredSize

        // ------------------ YOUR ORIGINAL CODE BELOW ------------------

        JLabel l1=new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway",Font.BOLD,22));
        l1.setBounds(240,20,400,40);
        bg.add(l1);

        JLabel type=new JLabel("Account Type");
        type.setFont(new Font("Raleway",Font.BOLD,22));
        type.setBounds(80,120,180,30);
        bg.add(type);

        r1=new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway",Font.BOLD,16));
        r1.setBackground(Color.WHITE);
        r1.setBounds(80,160,200,25);
        bg.add(r1);

        r2=new JRadioButton("Fixed Deposite Account");
        r2.setFont(new Font("Raleway",Font.BOLD,16));
        r2.setBackground(Color.WHITE);
        r2.setBounds(330,160,250,25);
        bg.add(r2);

        r3=new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway",Font.BOLD,16));
        r3.setBackground(Color.WHITE);
        r3.setBounds(80,200,200,25);
        bg.add(r3);

        r4=new JRadioButton("Recuring Deposite Account");
        r4.setFont(new Font("Raleway",Font.BOLD,16));
        r4.setBackground(Color.WHITE);
        r4.setBounds(330,200,300,25);
        bg.add(r4);

        ButtonGroup groupaccount=new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);

        JLabel card=new JLabel("Card Number");
        card.setFont(new Font("Raleway",Font.BOLD,22));
        card.setBounds(80,280,180,30);
        bg.add(card);

        JLabel number=new JLabel("XXXX-XXXX-XXXX-4104");
        number.setFont(new Font("Raleway",Font.BOLD,22));
        number.setBounds(310,280,280,30);
        bg.add(number);

        JLabel carddetail=new JLabel("Your 16 Digit Card Number");
        carddetail.setFont(new Font("Raleway",Font.BOLD,12));
        carddetail.setBounds(80,310,280,30);
        bg.add(carddetail);

        JLabel pin=new JLabel("PIN:");
        pin.setFont(new Font("Raleway",Font.BOLD,22));
        pin.setBounds(80,350,180,30);
        bg.add(pin);

        JLabel pnumber=new JLabel("XXXX");
        pnumber.setFont(new Font("Raleway",Font.BOLD,22));
        pnumber.setBounds(310,350,280,30);
        bg.add(pnumber);

        JLabel pindetail=new JLabel("Your 4 Digit Password");
        pindetail.setFont(new Font("Raleway",Font.BOLD,12));
        pindetail.setBounds(80,380,280,30);
        bg.add(pindetail);

        JLabel services=new JLabel("Services Required");
        services.setFont(new Font("Raleway",Font.BOLD,22));
        services.setBounds(80,430,380,30);
        bg.add(services);

        c1=new JCheckBox("ATM Card");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setBounds(80,480,180,30);
        bg.add(c1);

        c2=new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setBounds(330,480,180,30);
        bg.add(c2);

        c3=new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setBounds(80,530,180,30);
        bg.add(c3);

        c4=new JCheckBox("EMAIL &SMS Alerts");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setBounds(330,530,180,30);
        bg.add(c4);

        c5=new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setBounds(80,580,180,30);
        bg.add(c5);

        c6=new JCheckBox("E-Statement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setBounds(330,580,180,30);
        bg.add(c6);

        c7=new JCheckBox("I hereby declaring that the above entered details are correct to the best of my knowledge");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway",Font.BOLD,12));
        c7.setBounds(80,660,650,30);
        bg.add(c7);

        submit =new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Raleway",Font.BOLD,14));
        submit.setBounds(230,720,120,30);
        submit.addActionListener(this);
        bg.add(submit);

        cancel =new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Raleway",Font.BOLD,14));
        cancel.setBounds(400,720,120,30);
        cancel.addActionListener(this);
        bg.add(cancel);

        // ------------------ FIX: SCROLLPANE ------------------

        JScrollPane scrollPane = new JScrollPane(
                bg,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        add(scrollPane);  // add scrollPane instead of bg

        // ------------------ FRAME SETTINGS ------------------
        setSize(850,800);  // smaller window, scrollable
        setLocation(350,0);
        setVisible(true);
        
        
      
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String accountType=null;
            if(r1.isSelected()){
                accountType="Saving Account";
            }else if(r2.isSelected()){
                accountType="Fixed Deposite Account";
            }else if(r3.isSelected()){
                accountType="Current Account";
            }else if(r4.isSelected()){
                accountType="Reccuring De[osite Account";
            }
            Random random=new Random();
            String cardnumber=""+Math.abs((random.nextLong() %900000000L )+5040936000000000L);
            
            String pinnumber=""+Math.abs((random.nextLong() %9000L)+1000L);
            
            String facility="";
            if(c1.isSelected()){
                facility=facility+"ATM Card";
            }
            else if(c2.isSelected()){
                facility=facility+"Internet Banking";
            }
            else if(c3.isSelected()){
                facility=facility+"Mobile Banking";
            }
            else if(c4.isSelected()){
                facility=facility+"EMAIL &SMS Alerts";
            }
            else if(c5.isSelected()){
                facility=facility+"Cheque Book";
            }
            else if(c6.isSelected()){
                facility=facility+"E-Satement";
            }
           try{
               if(accountType.equals("")){
                   JOptionPane.showMessageDialog(null,"Account Type is Required");
               }
               else {
                   Conn conn=new Conn();
                   String query1 = "INSERT INTO signupthree (formno, accountType, cardnumber, pin, facility) "
        + "VALUES ('" + formno + "', '" + accountType + "', '" + cardnumber + "', '" + pinnumber + "', '" + facility + "')";
conn.s.executeUpdate(query1);

                   String query2="insert into login values ('"+formno+"', '"+cardnumber+"', '" + pinnumber+ "')";
                 conn.s.executeUpdate(query2);
             JOptionPane.showMessageDialog(null,"Card Number: "+ cardnumber+" \n Pin: "+pinnumber);
             setVisible(false);
             new Deposit(pinnumber).setVisible(false);
             
             
             
               }
           }catch(Exception e){
               System.out.println(e);
           }
       }else if(ae.getSource()==cancel){
          setVisible(false);
          new Login().setVisible(true);
        }
            
    }
    public static void main(String args[]) {
        new SignUpThree("");
    }
}
