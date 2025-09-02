package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Update_info  extends JFrame implements ActionListener {
    JLabel nameText;
    JTextField addressText,cityText,stateText,emailText,phoneText;
    String meter;
    JButton update,cancel;
    Update_info(String meter){
        super("PowerLedger - Update information");
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        this.meter=meter;
        setBounds(400,150,777,450);
        getContentPane().setBackground(new Color(229,255,227));
        setLayout(null);


        JLabel heading=new JLabel("Update Customer Information");
        heading.setBounds(50,10,400,40);
        heading.setFont(new Font("serif",Font.BOLD,20));
        add(heading);

        JLabel name=new JLabel("Name");
        name.setBounds(30,70,100,20);
        name.setFont(new Font("serif",Font.BOLD,13));
        add(name);

        nameText=new JLabel("");
        nameText.setBounds(150,70,200,20);
        nameText.setFont(new Font("serif",Font.BOLD,13));
        add(nameText);

///meter number
        JLabel meterNo=new JLabel("Meter Number");
        meterNo.setBounds(30,110,100,20);
        meterNo.setFont(new Font("serif",Font.BOLD,13));
        add(meterNo);


        JLabel meterText=new JLabel("");
        meterText.setBounds(150,110,200,20);
        meterText.setFont(new Font("serif",Font.BOLD,13));
        add(meterText);
/// address
        JLabel address=new JLabel("Address");
        address.setBounds(30,150,100,20);
        address.setFont(new Font("serif",Font.BOLD,13));
        add(address);


        addressText=new JTextField("");
        addressText.setBounds(150,150,200,20);
        addressText.setFont(new Font("serif",Font.BOLD,13));
        add(addressText);
 ///city
        JLabel city=new JLabel("City");
        city.setBounds(30,190,100,20);
        city.setFont(new Font("serif",Font.BOLD,13));
        add(city);


        cityText=new JTextField("");
        cityText.setBounds(150,190,200,20);
        cityText.setFont(new Font("serif",Font.BOLD,13));
        add(cityText);

 ///  state
        JLabel state=new JLabel("State");
        state.setBounds(30,230,100,20);
        state.setFont(new Font("serif",Font.BOLD,13));
        add(state);


        stateText=new JTextField("");
        stateText.setBounds(150,230,200,20);
        stateText.setFont(new Font("serif",Font.BOLD,13));
        add(stateText);

 ///email
        JLabel email=new JLabel("E-mail");
        email.setBounds(30,270,100,20);
        email.setFont(new Font("serif",Font.BOLD,13));
        add(email);


        emailText=new JTextField("");
        emailText.setBounds(150,270,200,20);
        emailText.setFont(new Font("serif",Font.BOLD,13));
        add(emailText);

 ///phone
        JLabel phone=new JLabel("Phone Number");
        phone.setBounds(30,310,100,20);
        phone.setFont(new Font("serif",Font.BOLD,13));
        add(phone);


        phoneText=new JTextField("");
        phoneText.setBounds(150,310,200,20);
        phoneText.setFont(new Font("serif",Font.BOLD,13));
        add(phoneText);

        try{
           Database c=new Database();
            ResultSet resultSet=c.statement.executeQuery("SELECT * FROM new_customer WHERE meter_no = '"+meter+"'");
           if (resultSet.next()){
               nameText.setText(resultSet.getString("name"));
               meterText.setText(resultSet.getString("meter_no"));
               addressText.setText(resultSet.getString("address"));
               cityText.setText(resultSet.getString("city"));
               stateText.setText(resultSet.getString("state"));
               emailText.setText(resultSet.getString("email"));
               phoneText.setText(resultSet.getString("phone_no"));
           }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        update=new JButton("Update");
        update.setBackground(new Color(33,106,145));
        update.setForeground(Color.white);
        update.setBounds(50,360,120,25);
        add(update);
        update.addActionListener(this);

        cancel=new JButton("Cancel");
        cancel.setBackground(new Color(33,106,145));
        cancel.setForeground(Color.white);
        cancel.setBounds(200,360,120,25);
        add(cancel);
        cancel.addActionListener(this);


        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/update_info.png"));
        Image image=imageIcon.getImage().getScaledInstance(250,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2=new ImageIcon(image);
        JLabel imageLable=new JLabel(imageIcon2);
        imageLable.setBounds(360,0,400,410);
        add(imageLable);


        setVisible(true);
        setResizable(false);
    }



    public static void main(String[] args) {
        new Update_info("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource()==update){
          String saddress=addressText.getText();
          String scity=cityText.getText();
          String sstate=stateText.getText();
          String semail=emailText.getText();
          String sphone=phoneText.getText();

          try{
            Database c=new Database();
            c.statement.executeUpdate("UPDATE new_customer set address ='"+saddress+"',city ='"+scity+"',state='"+sstate+"',email ='"+semail+"', phone_no='"+sphone+"' WHERE meter_no ='"+meter+"'");
            JOptionPane.showMessageDialog(null,"User Information Updated");
            setVisible(false);
          } catch (Exception ex) {
              throw new RuntimeException(ex);
          }
      }
      else {
          setVisible(false);
      }
    }
}
