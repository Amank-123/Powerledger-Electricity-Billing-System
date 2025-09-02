package electricity.billing.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.ResultSet;


public class CustomerDetail extends JFrame implements ActionListener {

    Choice searchMeterCho,searchNameCho;
    JTable table;
    JButton search,print,close;
    CustomerDetail(){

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

  ///search by name
        JLabel searchName=new JLabel("Search by name");
        searchName.setBounds(400,20,100,20);
        add(searchName);

        searchNameCho= new Choice();
        searchNameCho.setBounds(520,20,150,20);
        add(searchNameCho);

        try{
            Database c=new Database();
            ResultSet resultSet=c.statement.executeQuery("SELECT * FROM new_customer");
            while(resultSet.next()){
                searchMeterCho.add(resultSet.getString("meter_no"));
                searchNameCho.add(resultSet.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table =new JTable();

        try{
          Database c=new Database();
          ResultSet resultSet= c.statement.executeQuery("SELECT * FROM new_customer");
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
        setResizable(false);
    }
    public static void main(String[] args) {
        new CustomerDetail();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==search){
            String Query_search="SELECT * FROM new_customer WHERE meter_no = '"+searchMeterCho.getSelectedItem()+"'and name ='"+searchNameCho.getSelectedItem()+"'";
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
//            setVisible(false);
            dispose();
        }
    }
}
