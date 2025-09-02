package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PayBill extends JFrame implements ActionListener {
    String meter;
    Choice monthcho;
    JButton pay, back;
    JLabel StatusText;
    PayBill(String meter){
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());

        setTitle("PowerLedger-Pay bill"); // Set
        this.meter=meter;
        setBounds(550,110,500,570);
        getContentPane().setBackground(new Color(230, 242, 255)); // Light blue background
        setResizable(false);
        setLayout(null);

        JLabel heading=new JLabel("Pay Bill");
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        heading.setForeground(new Color(25, 60, 102));
        heading.setBounds(200,10,400,30);
        add(heading);
/// meter number
        JLabel meterNumber=new JLabel("Meter Number");
        meterNumber.setFont(new Font("Tahoma",Font.BOLD,13));
        meterNumber.setForeground(new Color(25, 60, 102));
        meterNumber.setBounds(35,80,200,20);
        add(meterNumber);

        JLabel meterNumberText=new JLabel("");
        meterNumberText.setFont(new Font("Tahoma",Font.BOLD,13));
        meterNumberText.setBounds(300,80,200,20);
        add(meterNumberText);
/// name
        JLabel name=new JLabel("Name");
        name.setFont(new Font("Tahoma",Font.BOLD,13));
        name.setBounds(35,140,200,20);
        name.setForeground(new Color(25, 60, 102));
        add(name);

        JLabel nameText=new JLabel("");
        nameText.setFont(new Font("Tahoma",Font.BOLD,13));
        nameText.setBounds(300,140,200,20);
        add(nameText);
///month
        JLabel month=new JLabel("Month");
        month.setFont(new Font("Tahoma",Font.BOLD,13));
        month.setBounds(35,200,200,20);
        month.setForeground(new Color(25, 60, 102));
        add(month);

        monthcho=new Choice();
        monthcho.add("January");
        monthcho.add("February");
        monthcho.add("March");
        monthcho.add("April");
        monthcho.add("May");
        monthcho.add("June");
        monthcho.add("July");
        monthcho.add("August");
        monthcho.add("September");
        monthcho.add("October");
        monthcho.add("November");
        monthcho.add("December");
        monthcho.setBounds(300,200,150,20);
        add(monthcho);

/// unit
        JLabel unit=new JLabel("Unit");
        unit.setFont(new Font("Tahoma",Font.BOLD,13));
        unit.setBounds(35,260,200,20);
        unit.setForeground(new Color(25, 60, 102));
        add(unit);

        JLabel unitText=new JLabel("");
        unitText.setFont(new Font("Tahoma",Font.BOLD,13));
        unitText.setBounds(300,260,200,20);
        add(unitText);

/// total bill
        JLabel TotalBill=new JLabel("Total Bill");
        TotalBill.setFont(new Font("Tahoma",Font.BOLD,13));
        TotalBill.setBounds(35,320,200,20);
        TotalBill.setForeground(new Color(25, 60, 102));
        add(TotalBill);

        JLabel TotalBillText=new JLabel("");
        TotalBillText.setFont(new Font("Tahoma",Font.BOLD,13));
        TotalBillText.setBounds(300,320,200,20);
        add(TotalBillText);

/// status
        JLabel status=new JLabel("Status");
        status.setFont(new Font("Tahoma",Font.BOLD,13));
        status.setBounds(35,380,200,20);
        status.setForeground(new Color(25, 60, 102));
        add(status);

        StatusText=new JLabel("");
        StatusText.setFont(new Font("Tahoma",Font.BOLD,13));
        StatusText.setForeground(Color.red);
        StatusText.setBounds(300,380,200,20);
        add(StatusText);

        try{
            Database c=new Database();
            ResultSet resultSet=c.statement.executeQuery("SELECT * FROM new_customer WHERE meter_no ='"+meter+"'");
            if (resultSet.next()){
                meterNumberText.setText(resultSet.getString("meter_no"));
                nameText.setText(resultSet.getString("name"));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        monthcho.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                Database c = new Database();
                try {
                    String query = "SELECT * FROM bill WHERE meter_no = '" + meter + "' AND month = '" + monthcho.getSelectedItem() + "'";
                    System.out.println("Executing Query: " + query); // Debugging statement
                    ResultSet resultSet = c.statement.executeQuery(query);

                    if (resultSet.next()) {
                        unitText.setText(resultSet.getString("unit"));
                        TotalBillText.setText(resultSet.getString("total_bill"));
                       String status=resultSet.getString("status");

                       StatusText.setText(status);{
                           if("Paid".equalsIgnoreCase(status)){
                               StatusText.setForeground(Color.green);
                           }else {
                               StatusText.setForeground(Color.red);
                           }
                        }
                    } else {
                        unitText.setText("No Data");
                        TotalBillText.setText("No Data");
                        StatusText.setText("No Data");
                        System.out.println("No records found for this month.");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace(); // Print SQL errors
                }
            }
        });


        pay=new JButton("Pay");
        pay.setBackground( new Color(25, 60, 102));
        pay.setForeground(Color.white);
        pay.setFont(new Font("Tahoma",Font.BOLD,14));
        pay.setBounds(80,460,110,35);
        add(pay);

        back=new JButton("Back");
        back.setBackground( new Color(25, 60, 102));
        back.setForeground(Color.white);
        back.setFont(new Font("Tahoma",Font.BOLD,14));
        back.setBounds(270,460,110,35);
        add(back);
        pay.addActionListener(this);
        back.addActionListener(this);
        setVisible(true);
    }

    public static void main(String[] args) {
     new PayBill("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == pay) {
            Database c = new Database();
            try {
                // Check current status of the bill
                String query = "SELECT status FROM bill WHERE meter_no = '" + meter + "' AND month = '" + monthcho.getSelectedItem() + "'";
                ResultSet resultSet = c.statement.executeQuery(query);

                if (resultSet.next()) {
                    String status = resultSet.getString("status");

                    if ("Paid".equalsIgnoreCase(status)) {
                        JOptionPane.showMessageDialog(null, "Bill is already paid!", "Payment Status", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        // If not paid, update the status
                        c.statement.executeUpdate("UPDATE bill SET status ='Paid' WHERE meter_no = '" + meter + "' AND month = '" + monthcho.getSelectedItem() + "'");

                        StatusText.setText("Paid");
                        StatusText.setForeground(Color.GREEN);

                        JOptionPane.showMessageDialog(null, "Payment Successful!", "Payment Status", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    // If no data exists for the selected month
                    JOptionPane.showMessageDialog(null, "Bill is not generated yet!", "Payment Status", JOptionPane.WARNING_MESSAGE);
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error processing payment!", "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

}
