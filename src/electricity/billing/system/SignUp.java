package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class SignUp extends JFrame implements ActionListener {

    JButton create, back;
    Choice loginAsCho;
    TextField meterText, EmployerText, userNameText, nameText, passwordText;

    SignUp() {
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());

        setTitle("PowerLedger-SignUp"); // Set window title
        getContentPane().setBackground(new Color(180, 220, 240));

        JLabel createAs = new JLabel("Create Account As");
        createAs.setBounds(30, 25, 125, 20);
        add(createAs);

        loginAsCho = new Choice();
        loginAsCho.add("Administrator");
        loginAsCho.add("Customer");
        loginAsCho.setBounds(170, 25, 120, 20);
        add(loginAsCho);

        JLabel meterNo = new JLabel("Meter Number");
        meterNo.setBounds(30, 80, 125, 20);
        meterNo.setVisible(false);
        add(meterNo);

        meterText = new TextField();
        meterText.setBounds(170, 80, 125, 20);
        meterText.setVisible(false);
        add(meterText);



        // User name
        JLabel Username = new JLabel("User name");
        Username.setBounds(30, 120, 125, 20);
        Username.setVisible(true);
        add(Username);

        userNameText = new TextField();
        userNameText.setBounds(170, 120, 125, 20);
        userNameText.setVisible(true);
        add(userNameText);

        // Name
        JLabel name = new JLabel("Name");
        name.setBounds(30, 160, 125, 20);
        name.setVisible(true);
        add(name);


        nameText = new TextField("");
        nameText.setBounds(170, 160, 125, 20);
        nameText.setVisible(true);
        add(nameText);

        meterText.addFocusListener(new FocusListener(){

            @Override
            public void focusGained(FocusEvent e) {

            }

            @Override
            public void focusLost(FocusEvent e) {
                try{
                    Database c=new Database();
                    ResultSet resultSet=c.statement.executeQuery("SELECT * FROM Signup WHERE meter_no = '"+meterText.getText()+"'");
                    if (resultSet.next()){
                        nameText.setText(resultSet.getString("name"));
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        // Password
        JLabel password = new JLabel("Password");
        password.setBounds(30, 200, 125, 20);
        password.setVisible(true);
        add(password);

        passwordText = new TextField();
        passwordText.setBounds(170, 200, 125, 20);
        passwordText.setVisible(true);
        add(passwordText);

        loginAsCho.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String user = loginAsCho.getSelectedItem();
                if (user.equals("Customer")) {
                    nameText.setEditable(false);
                    meterNo.setVisible(true);
                    meterText.setVisible(true);
                } else {

                    meterNo.setVisible(false);
                    meterText.setVisible(false);
                }
            }
        });

        create = new JButton("Create");
        create.setBackground(new Color(41, 128, 185, 255));
        create.setForeground(Color.white);
        create.setBounds(30, 250, 260, 27); // Moved up
        create.addActionListener(this);
        add(create);

        back = new JButton("Back");
        back.setBackground(Color.white);
        back.setForeground(Color.black);
        back.setBounds(30, 290, 260, 27); // Moved up
        back.addActionListener(this);
        add(back);

        ImageIcon boyIcom = new ImageIcon(ClassLoader.getSystemResource("icon/group.png"));
        Image boyImg = boyIcom.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon boyIcon2 = new ImageIcon(boyImg);
        JLabel boylabel = new JLabel(boyIcon2);
        boylabel.setBounds(320, 40, 230, 250);
        add(boylabel);

        setSize(600, 380); // Adjusted height accordingly
        setLocation(500, 200);
        setLayout(null);
        setVisible(true);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == create) {
            String sloginAs = loginAsCho.getSelectedItem();
            String susername = userNameText.getText();
            String spassword = passwordText.getText();
            String sname = nameText.getText();
            String smeter = meterText.getText();
            try {
                Database c = new Database();
                String query = null;
                if(sloginAs.equals("Administrator")) {
                    query = "insert into Signup values('" + smeter + "','" + susername + "','" + sname + "','" + spassword + "','" + sloginAs + "')";
                }
                else {
                    query = "update Signup set username = '"+susername+"', password ='"+spassword+"', usertype= '"+sloginAs+"'where meter_no='"+smeter+"'";
                }
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Account successfully created");
                setVisible(false);
                new Login();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new SignUp();
    }
}
