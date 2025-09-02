package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame  implements ActionListener {
    String accType ,meter_pass;
    Main_class(String accType,String meter_pass){

        super("PowerLedger-Main Panel");
        this.accType=accType;
        this.meter_pass=meter_pass;
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/main.jpg"));
        Image image=imageIcon.getImage().getScaledInstance(1530,830,Image.SCALE_DEFAULT);
        ImageIcon imageIcon2=new ImageIcon(image);
        JLabel imageLable=new JLabel(imageIcon2);
        add(imageLable);

        JMenuBar menuBar=new JMenuBar();
        setJMenuBar(menuBar);
/// menu
        JMenu menu =new JMenu(" Menu");
        menu.setFont(new Font("SansSerif",Font.PLAIN,15));


        JMenuItem  newCustomer=new JMenuItem("New Customer");
        newCustomer.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon customerImg = new ImageIcon(ClassLoader.getSystemResource("icon/new-account.png"));
        Image customerImage = customerImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        newCustomer.setIcon(new ImageIcon(customerImage));
        menu.add(newCustomer);
        newCustomer.addActionListener(this);


        JMenuItem  customerDetails=new JMenuItem("Customer Details");
        customerDetails.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon customerDetailsImg = new ImageIcon(ClassLoader.getSystemResource("icon/customer_detail.png"));
        Image customerDetailsImage = customerDetailsImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        customerDetails.setIcon(new ImageIcon(customerDetailsImage));
        menu.add(customerDetails);
        customerDetails.addActionListener(this);

        JMenuItem DepositeDetails=new JMenuItem("Deposite Details");
        DepositeDetails.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon DepositeDetailsImg = new ImageIcon(ClassLoader.getSystemResource("icon/deposite_detail.png"));
        Image DepositeDetailsImage = DepositeDetailsImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        DepositeDetails.setIcon(new ImageIcon( DepositeDetailsImage));
        menu.add(DepositeDetails);
        DepositeDetails.addActionListener(this);

        JMenuItem CalculateBill=new JMenuItem("Calculate Bill");
        CalculateBill.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon CalculateBillImg = new ImageIcon(ClassLoader.getSystemResource("icon/calculate_bill.png"));
        Image CalculateBillImage = CalculateBillImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        CalculateBill.setIcon(new ImageIcon( CalculateBillImage));
        menu.add(CalculateBill);
        CalculateBill.addActionListener(this);

        JMenu info =new JMenu(" Information");
        info.setFont(new Font("SansSerif",Font.PLAIN,15));


        JMenuItem Upinfo=new JMenuItem("Update Information");
        Upinfo.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon UpinfoImg = new ImageIcon(ClassLoader.getSystemResource("icon/update_info.png"));
        Image UpinfoImage = UpinfoImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        Upinfo.setIcon(new ImageIcon( UpinfoImage));
        info.add(Upinfo);
        Upinfo.addActionListener(this);

        JMenuItem viewInfo=new JMenuItem("View Information");
        viewInfo.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  viewInfoImg = new ImageIcon(ClassLoader.getSystemResource("icon/view_info.png"));
        Image  viewInfoImage =  viewInfoImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        viewInfo.setIcon(new ImageIcon(  viewInfoImage));
        info.add( viewInfo);
        viewInfo.addActionListener(this);
        JMenu user =new JMenu(" User");
        user.setFont(new Font("SansSerif",Font.PLAIN,15));


        JMenuItem PayBill=new JMenuItem("Pay Bill");
        PayBill.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  PayBillImg = new ImageIcon(ClassLoader.getSystemResource("icon/pay_bill.png"));
        Image  PayBillImage =  PayBillImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        PayBill.setIcon(new ImageIcon(  PayBillImage));
        user.add( PayBill);
        PayBill.addActionListener(this);

        JMenuItem BillDetails=new JMenuItem("Bill Details");
        BillDetails.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  BillDetailsImg = new ImageIcon(ClassLoader.getSystemResource("icon/bill_detail.png"));
        Image  BillDetailsImage =  BillDetailsImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        BillDetails.setIcon(new ImageIcon(  BillDetailsImage));
        user.add( BillDetails);
        BillDetails.addActionListener(this);


        JMenu bill =new JMenu(" Bill");
        bill.setFont(new Font("SansSerif",Font.PLAIN,15));


        JMenuItem GenBill=new JMenuItem("Generate Bill");
        GenBill.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  GenBillImg = new ImageIcon(ClassLoader.getSystemResource("icon/generate_bill.png"));
        Image  GenBillImage =  GenBillImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        GenBill.setIcon(new ImageIcon(  GenBillImage));
        bill.add( GenBill);
        GenBill.addActionListener(this);

        JMenu utility =new JMenu(" Utility");
        utility.setFont(new Font("SansSerif",Font.PLAIN,15));


        JMenuItem notepad =new JMenuItem("Notepad");
        notepad.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  notepadImg = new ImageIcon(ClassLoader.getSystemResource("icon/Notepad.png"));
        Image  notepadImage =  notepadImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        notepad.setIcon(new ImageIcon(  notepadImage));
        utility.add( notepad);
        notepad.addActionListener(this);

        JMenuItem Calculator =new JMenuItem("Calculator");
        Calculator.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  CalculatorImg = new ImageIcon(ClassLoader.getSystemResource("icon/Calculator.png"));
        Image  CalculatorImage =  CalculatorImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        Calculator.setIcon(new ImageIcon(  CalculatorImage));
        utility.add( Calculator);
        Calculator.addActionListener(this);

        JMenu exit =new JMenu(" Exit");
        exit.setFont(new Font("SansSerif",Font.PLAIN,15));


        JMenuItem ex =new JMenuItem("exit");
        ex.setFont(new Font("SansSerif",Font.PLAIN,13));
        ImageIcon  exImg = new ImageIcon(ClassLoader.getSystemResource("icon/exit.png"));
        Image  exImage =  exImg.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        ex.setIcon(new ImageIcon(  exImage));
        exit.add( ex);
        ex.addActionListener(this);
if(accType.equals("Administrator")){
    menuBar.add(menu);
}else {

    menuBar.add(bill);
    menuBar.add(user);
    menuBar.add(info);
}
        menuBar.add(utility);
        menuBar.add(exit);

        setLayout(new FlowLayout());
        setVisible(true);
    }

    public static void main(String[] args) {
    new Main_class("","");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String msg=e.getActionCommand();
        if (msg.equals("New Customer")){
            new NewCustomer();
        } else if (msg.equals("Customer Details")) {
            new CustomerDetail();
        } else if (msg.equals("Deposite Details")) {
            new Deposite_details();
        } else if (msg.equals("Calculate Bill")) {
            new Calculate_Bill();
        } else if (msg.equals("View Information")) {
            new View_Info(meter_pass);
        } else if (msg.equals("Update Information")) {
            new Update_info(meter_pass);
        } else if (msg.equals("Bill Details")) {
            new Bill_Detail(meter_pass);
        } else if (msg.equals("Calculator")) {
           try{
             Runtime.getRuntime().exec("calc.exe");
           } catch (Exception ex) {
               throw new RuntimeException(ex);
           }
        } else if (msg.equals("Notepad")) {
            try{
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        } else if (msg.equals("exit")) {
          setVisible(false);
            new Login();
        } else if (msg.equals("Pay Bill")) {
            new PayBill(meter_pass);
        } else if (msg.equals("Generate Bill")) {
            new Generate_Bill(meter_pass);
        }
    }
}
