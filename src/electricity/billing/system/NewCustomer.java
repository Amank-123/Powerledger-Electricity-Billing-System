package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class NewCustomer extends JFrame implements ActionListener {
    JLabel heading, customerName, meterNum, meterNumText, address, city, state, email, phone;
    TextField nameText, addressText, cityText, stateText, emailText, phoneText;
    JButton next, cancel;

    NewCustomer() {
        super("PowerLedger - New Customer");
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        // Panel with Dark Blue Background
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95)); // Dark Blue
        panel.setBounds(0, 0, 500, 500);
        add(panel);

        // Heading Label
        heading = new JLabel("New Customer", SwingConstants.CENTER);
        heading.setBounds(100, 10, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        panel.add(heading);

        // Customer Name
        customerName = new JLabel("Customer Name:");
        customerName.setBounds(50, 80, 150, 25);
        customerName.setFont(new Font("Tahoma", Font.BOLD, 14));
        customerName.setForeground(Color.WHITE);
        panel.add(customerName);

        nameText = new TextField();
        nameText.setBounds(220, 80, 200, 25);
        nameText.setBackground(new Color(227, 233, 243)); // Light Blue
        panel.add(nameText);

        // Meter Number
        meterNum = new JLabel("Meter Number:");
        meterNum.setBounds(50, 120, 150, 25);
        meterNum.setFont(new Font("Tahoma", Font.BOLD, 14));
        meterNum.setForeground(Color.WHITE);
        panel.add(meterNum);

        meterNumText = new JLabel();
        meterNumText.setBounds(220, 120, 200, 25);
        meterNumText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        meterNumText.setForeground(Color.WHITE);
        panel.add(meterNumText);

        // Generate random meter number
        Random ran = new Random();
        long number = Math.abs(ran.nextLong() % 1000000);
        meterNumText.setText("" + number);

        // Address
        address = new JLabel("Address:");
        address.setBounds(50, 160, 150, 25);
        address.setFont(new Font("Tahoma", Font.BOLD, 14));
        address.setForeground(Color.WHITE);
        panel.add(address);

        addressText = new TextField();
        addressText.setBounds(220, 160, 200, 25);
        addressText.setBackground(new Color(227, 233, 243));
        panel.add(addressText);

        // City
        city = new JLabel("City:");
        city.setBounds(50, 200, 150, 25);
        city.setFont(new Font("Tahoma", Font.BOLD, 14));
        city.setForeground(Color.WHITE);
        panel.add(city);

        cityText = new TextField();
        cityText.setBounds(220, 200, 200, 25);
        cityText.setBackground(new Color(227, 233, 243));
        panel.add(cityText);

        // State
        state = new JLabel("State:");
        state.setBounds(50, 240, 150, 25);
        state.setFont(new Font("Tahoma", Font.BOLD, 14));
        state.setForeground(Color.WHITE);
        panel.add(state);

        stateText = new TextField();
        stateText.setBounds(220, 240, 200, 25);
        stateText.setBackground(new Color(227, 233, 243));
        panel.add(stateText);

        // Email
        email = new JLabel("E-mail:");
        email.setBounds(50, 280, 150, 25);
        email.setFont(new Font("Tahoma", Font.BOLD, 14));
        email.setForeground(Color.WHITE);
        panel.add(email);

        emailText = new TextField();
        emailText.setBounds(220, 280, 200, 25);
        emailText.setBackground(new Color(227, 233, 243));
        panel.add(emailText);

        // Phone
        phone = new JLabel("Phone Number:");
        phone.setBounds(50, 320, 150, 25);
        phone.setFont(new Font("Tahoma", Font.BOLD, 14));
        phone.setForeground(Color.WHITE);
        panel.add(phone);

        phoneText = new TextField();
        phoneText.setBounds(220, 320, 200, 25);
        phoneText.setBackground(new Color(227, 233, 243));
        panel.add(phoneText);

        // Next Button
        next = new JButton("Next");
        next.setBounds(80, 390, 130, 30);
        next.setBackground(new Color(0, 123, 255)); // Deep Blue
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Tahoma", Font.BOLD, 14));
        next.addActionListener(this);
        panel.add(next);

        // Cancel Button
        cancel = new JButton("Cancel");
        cancel.setBounds(270, 390, 130, 30);
        cancel.setBackground(new Color(243, 242, 242)); // Red
        cancel.setForeground(Color.black);
        cancel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        cancel.addActionListener(this);
        panel.add(cancel);

        // Set Layout and Add Panel
        setLayout(new BorderLayout());
        add(panel);

        // Right-side Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/new-account.png"));
        Image i2 = i1.getImage().getScaledInstance(215, 230, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imgLabel = new JLabel(i3);
        imgLabel.setBounds(500, 100, 225, 400);
        add(imgLabel,"West");

        // Frame Settings
        getContentPane().setBackground(new Color(252, 243, 243)); // Light Gray Background
        setSize(700, 500);
        setLocation(400, 200);
        setVisible(true);
        setResizable(false);
    }

    public static void main(String[] args) {
        new NewCustomer();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
if(e.getSource()==next){
    String sname=nameText.getText();
    String smeter=meterNumText.getText();
    String saddress=addressText.getText();
    String scity=cityText.getText();
    String sState=stateText.getText();
    String semail=emailText.getText();
    String sphone=phoneText.getText();

    String query_customer="insert into new_customer values('"+sname+"','"+smeter+"','"+saddress+"','"+scity+"','"+sState+"','"+semail+"','"+sphone+"')";
    String query_signup="insert into Signup values('"+smeter+"','','"+sname+"','','')";
    try{
        Database c=new Database();
        c.statement.executeUpdate(query_customer);
        c.statement.executeUpdate(query_signup);
        JOptionPane.showMessageDialog(null,"Customer details added successsfullty");
        setVisible(false);
        new MeterInfo(smeter);

    } catch (Exception ex) {
        ex.printStackTrace();
    }
}
else{
    setVisible(false);
}
    }

}
