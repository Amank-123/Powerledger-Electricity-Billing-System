package electricity.billing.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.ResultSet;

public class Deposite_details extends JFrame implements ActionListener {
    Choice searchMeterCho,searchByMonthCho;
    JTable table;
    JButton search,print,close;
    Deposite_details(){
        setResizable(false);
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        setTitle("PowerLedger-Customer Detail");
        getContentPane().setBackground(new Color(230, 242, 255));
        setSize(700,500);
        setLocation(400,200);
        setLayout(null);
        JLabel searchMeter=new JLabel("Search by meter number");
        searchMeter.setBounds(20,20,150,20);
        add(searchMeter);

        searchMeterCho= new Choice();
        searchMeterCho.setBounds(180,20,150,20);
        add(searchMeterCho);
        // Populate meter number dropdown
        try {
            Database c = new Database();
            ResultSet resultSet = c.statement.executeQuery("SELECT DISTINCT meter_no FROM bill");
            while (resultSet.next()) {
                searchMeterCho.add(resultSet.getString("meter_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        ///search by name
        JLabel searchByMonth=new JLabel("Search by month");
        searchByMonth.setBounds(400,20,100,20);
        add(searchByMonth);

        searchByMonthCho= new Choice();
        searchByMonthCho.add("January");
        searchByMonthCho.add("February");
        searchByMonthCho.add("March");
        searchByMonthCho.add("April");
        searchByMonthCho.add("May");
        searchByMonthCho.add("June");
        searchByMonthCho.add("July");
        searchByMonthCho.add("August");
        searchByMonthCho.add("September");
        searchByMonthCho.add("October");
        searchByMonthCho.add("November");
        searchByMonthCho.add("December");
        searchByMonthCho.setBounds(520,20,150,20);
        add(searchByMonthCho);



        table =new JTable();
        try{
            Database c=new Database();
            ResultSet resultSet= c.statement.executeQuery("SELECT * FROM bill");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }
        JScrollPane scrollBar=new JScrollPane(table);
        scrollBar.setBounds(0,100,700,500);
        scrollBar.setBackground(Color.white);
        add(scrollBar);

        search= new JButton("Search");
        search.setBackground(new Color(25, 60, 102));
        search.setForeground(Color.white);
        search.setBounds(20,70,80,20);
        add(search);
        search.addActionListener(this);

        print= new JButton("Print");
        print.setBackground(new Color(25, 60, 102));
        print.setForeground(Color.white);
        print.setBounds(120,70,80,20);
        add(print);
        print.addActionListener(this);

        close= new JButton("Close");
        close.setBackground(Color.white);
        close.setBounds(590,70,80,20);
        add(close);
        close.addActionListener(this);

        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==search){
            String Query_search="SELECT * FROM bill WHERE meter_no = '"+searchMeterCho.getSelectedItem()+"'and month ='"+searchByMonthCho.getSelectedItem()+"'";
            try{
                Database c=new Database();
                ResultSet resultSet=c.statement.executeQuery(Query_search);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        else if(e.getSource()==print){
            try {
                table.print();
            } catch (PrinterException ex) {
                ex.printStackTrace();
            }

        }
        else {
            setVisible(false);
//            dispose();
        }
    }


    public static void main(String[] args) {
     new Deposite_details();
    }
}
