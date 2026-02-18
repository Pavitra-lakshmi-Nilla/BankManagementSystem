package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


    


public class SignUpTwo extends JFrame implements ActionListener{

   
    JTextField pan,adhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox religion1,category,occupation,education,income;
    String formno;
    SignUpTwo(String formno){
        this.formno=formno;
        setLayout(null);
        
        setTitle ("NEW ACCOUNT APPLICATION FORM PAGE 2");
     
        JLabel additionalDetails=new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);
        
        JLabel religion=new JLabel("Religion: ");
        religion.setFont(new Font("Raleway",Font.BOLD,20));
        religion.setBounds(100,140,100,30);
        add(religion);
        
        String valReligion[] ={"Hindu" ,"Muslim","Sikh","Christan","Other" };
         religion1 = new JComboBox (valReligion);
        religion1.setBounds(300,140,400,30);
        religion1.setBackground(Color.WHITE);
        add(religion1);
       
                
        JLabel categary=new JLabel("Categary: ");
        categary.setFont(new Font("Raleway",Font.BOLD,20));
        categary.setBounds(100,190,200,30);
        add(categary);
        
        String valCategory[]={"General","OBC","BC","SC","ST","Other"};
        category=new JComboBox(valCategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);
        
         JLabel dob=new JLabel("Income : ");
        dob.setFont(new Font("Raleway",Font.BOLD,20));
        dob.setBounds(100,240,200,30);
        add(dob);
        
        String incomeCategory[]={"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000"};
         income=new JComboBox(incomeCategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
        add(income);
        
        
        
         JLabel gender=new JLabel("Educational  ");
          gender.setFont(new Font("Raleway",Font.BOLD,20));          
        gender.setBounds(100,290,200,30);
        add(gender);
        
         
        
        JLabel email=new JLabel("Qualification : ");
          email.setFont(new Font("Raleway",Font.BOLD,20));          
        email.setBounds(100,315,200,30);
        add(email);
        
        String educationalValue[]={"Non-Graduation","Graduate","Post Graduate","Doctarate","Other"};
        education=new JComboBox(educationalValue);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.WHITE);
        add(education);
        
        
        
        JLabel marital=new JLabel("Occupation : ");
          marital.setFont(new Font("Raleway",Font.BOLD,20));          
        marital.setBounds(100,390,200,30);
        add(marital);
        
        String occupationValue[]={"Salaried","Self Employed","Business","Student","Retaired","Other"};
        occupation=new JComboBox(occupationValue);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        JLabel address=new JLabel("PAN Number : ");
          address.setFont(new Font("Raleway",Font.BOLD,20));          
        address.setBounds(100,440,200,30);
        add(address);
        
         pan=new JTextField();
        pan.setFont(new Font ("Raleway",Font.BOLD,14));
        pan.setBounds(300,440,400,30);
        add(pan);
        
        JLabel city=new JLabel("Adhar Number : ");
          city.setFont(new Font("Raleway",Font.BOLD,20));          
       city.setBounds(100,490,200,30);
        add(city);
        
         adhar=new JTextField();
        adhar.setFont(new Font ("Raleway",Font.BOLD,14));
        adhar.setBounds(300,490,400,30);
        add(adhar);
        
        JLabel state=new JLabel("Senior citizen : ");
          state.setFont(new Font("Raleway",Font.BOLD,20));          
       state.setBounds(100,540,200,30);
        add(state);
        
        syes =new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);
       
         sno =new JRadioButton("No");
        sno.setBounds(450,540,100,30);
         sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup maritalgroup=new ButtonGroup();
        maritalgroup.add(syes);
        maritalgroup.add(sno);
        
        
        JLabel pincode=new JLabel("Existing Acount : ");
          pincode.setFont(new Font("Raleway",Font.BOLD,20));          
      pincode.setBounds(100,590,200,30);
        add(pincode);
        
        
        eyes =new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
       
         eno =new JRadioButton("No");
        eno.setBounds(450,590,100,30);
         eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup emaritalgroup=new ButtonGroup();
        emaritalgroup.add(eyes);
        emaritalgroup.add(eno);
        
         next=new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Railway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    
     public void actionPerformed(ActionEvent ae){
         
        
         String sreligion=(String )religion1.getSelectedItem();
         String scategory=(String)category.getSelectedItem();
         String sincome=(String)income.getSelectedItem();
         String seducation=(String)education.getSelectedItem();
         String soccupation=(String)occupation.getSelectedItem();
         String seniorcitizen=null;

         if(syes.isSelected()){
             seniorcitizen = "Yes";
       
         }
          else if(sno.isSelected()){
              seniorcitizen="No";
          }
         
         String existingaccount=null;
         if(eyes.isSelected()){
             existingaccount="Yes";
         }
         else if(eno.isSelected()){
             existingaccount="No";
         }
         
         String span =pan.getText();
         String sadhar=adhar.getText();
        
         
         
         try{
                 Conn c=new Conn();
                 String query="insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+sadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
             c.s.executeUpdate(query);
//             SignUp3 Object
             setVisible(false);
             new SignUpThree(formno).setVisible(true);
         }catch(Exception e){
             System.out.println(e);
         }
     }
     
    public static void main(String args[]) {
      new SignUpTwo("");
    }
}

   

