package electricity.billing.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class Bill_Detail extends JFrame {
   String meter;
    Bill_Detail(String meter){
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        setTitle("PowerLedger-Bill Detail");
        this.meter=meter;
       setBounds(400,100,700,650);
       setLayout(null);
       getContentPane().setBackground(new Color(230, 242, 255));

       JTable table=new JTable();
       try{
        Database c=new Database();
        String query_bill="SELECT * FROM bill WHERE meter_no = '"+meter+"'";
        ResultSet resultSet=c.statement.executeQuery(query_bill);
        table.setModel(DbUtils.resultSetToTableModel(resultSet));
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
       JScrollPane sp=new JScrollPane(table);
       sp.setBounds(0,0,700,650);
       add(sp);
       setVisible(true);
       setResizable(false);
    }

    public static void main(String[] args) {
      new Bill_Detail("");
    }
}
