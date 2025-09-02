package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.ResultSet;

public class Generate_Bill extends JFrame implements ActionListener {
    String meter;
    Choice monthcho;
    JTextArea area;
    JButton bill, printBill;

    Generate_Bill(String meter) {
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        setTitle("PowerLedger-Generate Bill");
        this.meter = meter;
        setBounds(500, 20, 580, 750);
        setLayout(new BorderLayout());

        // Panel for Header
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel heading = new JLabel("Generate Bill");
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));

        JLabel meter_no = new JLabel("Meter No: " + meter);
        meter_no.setFont(new Font("Tahoma", Font.PLAIN, 14));

        // Month Selection
        monthcho = new Choice();
        String[] months = { "January", "February", "March", "April", "May", "June", "July",
                "August", "September", "October", "November", "December" };
        for (String m : months) {
            monthcho.add(m);
        }

        panel.add(heading);
        panel.add(meter_no);
        panel.add(monthcho);

        // JTextArea for Bill Display
        area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setEditable(false);
        area.setText("\n\n\t Click on 'Generate Bill' to see details.");
        JScrollPane pane = new JScrollPane(area);

        // Button to Generate Bill
        bill = new JButton("Generate Bill");
        bill.addActionListener(this);

        // Button to Print Bill
        printBill = new JButton("Print Bill");
        printBill.addActionListener(e -> printBill()); // Add action for printing

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(bill);
        buttonPanel.add(printBill);

        // Adding Components
        add(panel, BorderLayout.NORTH);
        add(pane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
        setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            Database c = new Database();
            String smonth = monthcho.getSelectedItem();
            area.setText("\n  PowerLedger Power Limited  \n");
            area.append("  ELECTRICITY BILL FOR " + smonth.toUpperCase() + ", 2023\n");
            area.append("-------------------------------------------------------------\n\n");

            // Fetch Customer Details
            ResultSet rs = c.statement.executeQuery("SELECT * FROM new_customer WHERE meter_no = '" + meter + "'");
            if (rs.next()) {
                area.append(String.format("  Customer Name       : %s\n", rs.getString("name")));
                area.append(String.format("  Meter Number        : %s\n", rs.getString("meter_no")));
                area.append(String.format("  Address             : %s\n", rs.getString("address")));
                area.append(String.format("  City                : %s\n", rs.getString("city")));
                area.append(String.format("  State               : %s\n", rs.getString("state")));
                area.append(String.format("  Email               : %s\n", rs.getString("email")));
                area.append(String.format("  Phone Number        : %s\n", rs.getString("phone_no")));
                area.append("-------------------------------------------------------------\n");
            }

            // Fetch Meter Info
            rs = c.statement.executeQuery("SELECT * FROM meter_info WHERE meter_number = '" + meter + "'");
            if (rs.next()) {
                area.append(String.format("  Meter Location      : %s\n", rs.getString("meter_location")));
                area.append(String.format("  Meter Type          : %s\n", rs.getString("meter_type")));
                area.append(String.format("  Phase Code          : %s\n", rs.getString("phase_code")));
                area.append(String.format("  Bill Type           : %s\n", rs.getString("bill_type")));
                area.append(String.format("  Days                : %s\n", rs.getString("days")));
                area.append("-------------------------------------------------------------\n");
            }

            // Fetch Tax Details
            rs = c.statement.executeQuery("SELECT * FROM tax");
            if (rs.next()) {
                area.append(String.format("  Cost Per Unit       : %s\n", rs.getString("cost_per_unit")));
                area.append(String.format("  Meter Rent          : %s\n", rs.getString("meter_rent")));
                area.append(String.format("  Service Charge      : %s\n", rs.getString("service_charge")));
                area.append(String.format("  Service Tax         : %s\n", rs.getString("service_tax")));
                area.append(String.format("  Swachh Bharat Cess  : %s\n", rs.getString("swacch_bharat")));
                area.append(String.format("  Fixed Tax           : %s\n", rs.getString("fixed_tax")));
                area.append("-------------------------------------------------------------\n");
            } else {
                area.append("\n No tax details found!\n");
            }

            // Fetch Bill Details
            rs = c.statement.executeQuery("SELECT * FROM bill WHERE meter_no = '" + meter + "' AND month = '" + smonth + "'");
            if (rs.next()) {
                String status = rs.getString("status"); // Get the payment status

                area.append(String.format("  Current Month       : %s\n", rs.getString("month")));
                area.append(String.format("  Units Consumed      : %s\n", rs.getString("unit")));
                area.append(String.format("  Total Charges       : %s\n", rs.getString("total_bill")));
                area.append(String.format("  Total Payable       : %s\n", rs.getString("total_bill")));

                // Display "Bill Paid" message if status is "Paid"
                if ("Paid".equalsIgnoreCase(status)) {
                    area.append("\n  ✅ BILL STATUS: PAID\n");
                } else {
                    area.append("\n  ⚠️ BILL STATUS: NOT PAID\n");
                }
            } else {
                area.append("\n No bill details found for this month!\n");
            }
            area.append("\n-------------------------------------------------------------\n");
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void printBill() {
        try {
            boolean printed = area.print(); // This uses JTextArea's built-in print method
            if (printed) {
                JOptionPane.showMessageDialog(this, "Bill Printed Successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Print Cancelled");
            }
        } catch (PrinterException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Printing Failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Generate_Bill("");
    }
}
