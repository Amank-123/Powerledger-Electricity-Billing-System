package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class Calculate_Bill extends JFrame implements ActionListener {

    JLabel nameText,addressText;
    JTextField unitText;
    Choice meternumCho,MonthCho;
    JButton submit,cancel;
    Calculate_Bill(){
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        setTitle("PowerLedger-Calculate Bill");
        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 242, 255));
        add(panel);

        JLabel heading =new JLabel("Calculate Bill");
        heading.setBounds(100,10,300,20);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(heading);

        JLabel meternum =new JLabel("Meter Number");
        meternum.setBounds(50,80,100,20);
        meternum.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(meternum);

        meternumCho = new Choice();
         try{
             Database c=new Database();
             ResultSet resultset=c.statement.executeQuery("SELECT * FROM new_customer");
             while (resultset.next()){
                 meternumCho.add(resultset.getString("meter_no"));
             }
         } catch (Exception e) {
             e.printStackTrace();
         }
         meternumCho.setBounds(180,80,130,20);
         panel.add(meternumCho);

        JLabel name =new JLabel("Name");
        name.setBounds(50,120,100,20);
        name.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(name);

        nameText =new JLabel("");
        nameText.setBounds(180,120,150,20);
        nameText.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(nameText);

        //address
        JLabel address =new JLabel("Address");
        address.setBounds(50,160,100,20);
        address.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(address);

        addressText =new JLabel("");
        addressText.setBounds(180,160,150,20);
        addressText.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(addressText);

        try {
            Database c=new Database();
            ResultSet resultSet=c.statement.executeQuery("SELECT * FROM new_customer WHERE meter_no ='"+meternumCho.getSelectedItem()+"'");
            if (resultSet.next()){
                nameText.setText(resultSet.getString("name"));
                addressText.setText(resultSet.getString("address"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
meternumCho.addItemListener(new ItemListener() {
    @Override
    public void itemStateChanged(ItemEvent e) {
        try {
            Database c=new Database();
            ResultSet resultSet=c.statement.executeQuery("SELECT * FROM new_customer WHERE meter_no ='"+meternumCho.getSelectedItem()+"'");
            if (resultSet.next()){
                nameText.setText(resultSet.getString("name"));
                addressText.setText(resultSet.getString("address"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
});
        JLabel UnitConsumed =new JLabel("Unit Consumed");
        UnitConsumed.setBounds(50,200,100,20);
        UnitConsumed.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(UnitConsumed);

        unitText =new JTextField("");
        unitText.setBounds(180,200,130,20);
        unitText.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(unitText);
//month
        JLabel month =new JLabel("Month");
        month.setBounds(50,240,100,20);
        month.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(month);

        MonthCho =new Choice();
        MonthCho.add("January");
        MonthCho.add("February");
        MonthCho.add("March");
        MonthCho.add("April");
        MonthCho.add("May");
        MonthCho.add("June");
        MonthCho.add("July");
        MonthCho.add("August");
        MonthCho.add("September");
        MonthCho.add("October");
        MonthCho.add("November");
        MonthCho.add("December");
        MonthCho.setBounds(180,240,130,20);
        MonthCho.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(MonthCho);

        submit=new JButton("Submit");
        submit.setBounds(60,300,100,25);
        submit.setBackground(Color.blue);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        panel.add(submit);

        cancel=new JButton("Cancel");
        cancel.setBounds(200,300,100,25);
        cancel.setBackground(Color.white);
        cancel.setForeground(Color.black);
        cancel.addActionListener(this);
        panel.add(cancel);

        setLayout(new BorderLayout());
        add(panel,"Center");
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        Image image=imageIcon.getImage().getScaledInstance(250,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel imageLabel=new JLabel(imageIcon1);
        add(imageLabel,"East");

        setSize(620,400);
        setLocation(400,200);
        setVisible(true);
        setResizable(false);
    }
    public static void main(String[] args) {
        new Calculate_Bill();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==submit){
           String smeterNO=meternumCho.getSelectedItem();
           String sunit =unitText.getText();
           String smonth=MonthCho.getSelectedItem();

           int totalBill=0;
           int units=Integer.parseInt(sunit);
           String query_tax="SELECT * FROM tax ";
           try{
              Database c=new Database() ;
              ResultSet resultSet=c.statement.executeQuery(query_tax);
              if(resultSet.next()){
                  totalBill+=units*Integer.parseInt(resultSet.getString("cost_per_unit"));
                  totalBill+=Integer.parseInt(resultSet.getString("meter_rent"));
                  totalBill+=Integer.parseInt(resultSet.getString("service_charge"));
                  totalBill+=Integer.parseInt(resultSet.getString("swacch_bharat"));
                  totalBill+=Integer.parseInt(resultSet.getString("fixed_tax"));
              }
           } catch (Exception ex) {
               ex.printStackTrace();
           }
           String  query_total_bill="INSERT into bill values('"+smeterNO+"','"+smonth+"','"+sunit+"','"+totalBill+"','Not Paid')";
           try{
               Database c=new Database();
               c.statement.executeUpdate(query_total_bill);
               JOptionPane.showMessageDialog(null,"Customer Bill Updated Successfully");
               setVisible(false);
           } catch (Exception ex) {
               ex.printStackTrace();
           }
       }
       else{
           setVisible(false);
       }
    }
}
