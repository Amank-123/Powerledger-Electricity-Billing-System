package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class View_Info extends JFrame implements ActionListener {
   String view;
   JButton cancel;
    View_Info(String view){
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        setTitle("PowerLedger- View Information");
        this.view=view;
        setBounds(420,170,650,450);

        getContentPane().setBackground(new Color(230, 242, 255));
        setLayout(null);
/// heading
        JLabel heading =new JLabel("View Customer Information");
        heading.setBounds(160,20,400,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,22));
        add(heading);

///name
        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(60,100,100,20);
        nameLabel.setFont(new Font("serif",Font.BOLD,15));
        add(nameLabel);

        JLabel nameLabelText = new JLabel("");
        nameLabelText.setBounds(160,100,100,20);
        nameLabelText.setFont(new Font("serif",Font.BOLD,13));
        add(nameLabelText);

///meter number
        JLabel meterno = new JLabel("Meter Number");
        meterno.setBounds(60,160,100,20);
        meterno.setFont(new Font("serif",Font.BOLD,15));
        add(meterno);

        JLabel meternoText = new JLabel("");
        meternoText.setBounds(160,160,100,20);
        meternoText.setFont(new Font("serif",Font.BOLD,13));
        add(meternoText);

/// Address
        JLabel address= new JLabel("Address");
        address.setBounds(60,220,100,20);
        address.setFont(new Font("serif",Font.BOLD,15));
        add(address);

        JLabel addressText = new JLabel("");
        addressText.setBounds(160,220,100,20);
        addressText.setFont(new Font("serif",Font.BOLD,13));
        add(addressText);

///city
        JLabel city= new JLabel("City");
        city.setBounds(60,280,100,20);
        city.setFont(new Font("serif",Font.BOLD,15));
        add(city);

        JLabel cityText = new JLabel("");
        cityText.setBounds(160,280,100,20);
        cityText.setFont(new Font("serif",Font.BOLD,13));
        add(cityText);

/// state
        JLabel state= new JLabel("State");
        state.setBounds(400,100,100,20);
        state.setFont(new Font("serif",Font.BOLD,15));
        add(state);

        JLabel stateText = new JLabel("");
        stateText.setBounds(500,100,100,20);
        stateText.setFont(new Font("serif",Font.BOLD,13));
        add(stateText);

  ///E-mail
        JLabel email= new JLabel("E-mail");
        email.setBounds(400,160,100,20);
        email.setFont(new Font("serif",Font.BOLD,15));
        add(email);

        JLabel emailText = new JLabel("");
        emailText.setBounds(500,160,100,20);
        emailText.setFont(new Font("serif",Font.BOLD,13));
        add(emailText);

  ///phone
        JLabel phone= new JLabel("Phone");
        phone.setBounds(400,220,100,20);
        phone.setFont(new Font("serif",Font.BOLD,15));
        add(phone);

        JLabel phoneText = new JLabel("");
        phoneText.setBounds(500,220,100,20);
        phoneText.setFont(new Font("serif",Font.BOLD,13));
        add(phoneText);

        try{
            Database c=new Database();
            ResultSet resultSet=c.statement.executeQuery("SELECT * FROM new_customer where meter_no= '"+view+"'");
            if (resultSet.next()){
                nameLabelText.setText(resultSet.getString("name"));
                meternoText.setText(resultSet.getString("meter_no"));
                addressText.setText(resultSet.getString("address"));
                cityText.setText(resultSet.getString("city"));
                stateText.setText(resultSet.getString("state"));
                emailText.setText(resultSet.getString("email"));
                phoneText.setText(resultSet.getString("phone_no"));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        cancel=new JButton("Cancel");
        cancel.setBackground(new Color(24,118,242));
        cancel.setForeground(Color.white);
        cancel.setBounds(420, 350,120,25);
        add(cancel);
        cancel.addActionListener(this);


        setVisible(true);
        setResizable(false);
    }
    public static void main(String[] args) {
        new View_Info("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if (e.getSource()==cancel)
         dispose();
    }
}
