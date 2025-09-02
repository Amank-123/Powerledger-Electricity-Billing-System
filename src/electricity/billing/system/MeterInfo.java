package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MeterInfo extends JFrame implements ActionListener {
    Choice meterLocCho, meterTypeCho, phaseCodeCho, billTypeCho;
    JButton submit;
    String mtrNumber;
    MeterInfo(String mtrNumber) {
        super("PowerLedger-Meter Information");
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/logo10.png"));
        setIconImage(icon.getImage());
        this.mtrNumber=mtrNumber;
        // Main Panel with Dark Blue Color
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 58, 95)); // Dark Blue
        panel.setBounds(0, 0, 500, 500);
        add(panel);

        // Heading Label (Centered with White Text)
        JLabel heading = new JLabel("Meter Information", SwingConstants.CENTER);
        heading.setBounds(100, 10, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        panel.add(heading);

        // Meter Number
        JLabel meterNumber = new JLabel("Meter Number:");
        meterNumber.setBounds(50, 80, 150, 25);
        meterNumber.setFont(new Font("Tahoma", Font.BOLD, 14));
        meterNumber.setForeground(Color.WHITE);
        panel.add(meterNumber);

        JLabel meterNumberText = new JLabel(mtrNumber); // Example meter number
        meterNumberText.setBounds(220, 80, 150, 25);
        meterNumberText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        meterNumberText.setForeground(Color.WHITE);
        panel.add(meterNumberText);

        // Meter Location Dropdown
        JLabel meterLoc = new JLabel("Meter Location:");
        meterLoc.setBounds(50, 120, 150, 25);
        meterLoc.setFont(new Font("Tahoma", Font.BOLD, 14));
        meterLoc.setForeground(Color.WHITE);
        panel.add(meterLoc);

        meterLocCho = new Choice();
        meterLocCho.add("Outside");
        meterLocCho.add("Inside");
        meterLocCho.setBounds(220, 120, 200, 25);
        meterLocCho.setBackground(new Color(227, 233, 243)); // Light Blue
        panel.add(meterLocCho);

        // Meter Type Dropdown
        JLabel meterType = new JLabel("Meter Type:");
        meterType.setBounds(50, 160, 150, 25);
        meterType.setFont(new Font("Tahoma", Font.BOLD, 14));
        meterType.setForeground(Color.WHITE);
        panel.add(meterType);

        meterTypeCho = new Choice();
        meterTypeCho.add("Electric Meter");
        meterTypeCho.add("Solar Meter");
        meterTypeCho.add("Smart Meter");
        meterTypeCho.setBounds(220, 160, 200, 25);
        meterTypeCho.setBackground(new Color(227, 233, 243));
        panel.add(meterTypeCho);

        // Phase Code Dropdown
        JLabel phaseCode = new JLabel("Phase Code:");
        phaseCode.setBounds(50, 200, 150, 25);
        phaseCode.setFont(new Font("Tahoma", Font.BOLD, 14));
        phaseCode.setForeground(Color.WHITE);
        panel.add(phaseCode);

        phaseCodeCho = new Choice();
        String[] phaseCodes = {"011", "022", "033", "044", "055", "066", "077", "088", "099"};
        for (String code : phaseCodes) {
            phaseCodeCho.add(code);
        }
        phaseCodeCho.setBounds(220, 200, 200, 25);
        phaseCodeCho.setBackground(new Color(227, 233, 243));
        panel.add(phaseCodeCho);

        // Bill Type Dropdown
        JLabel billType = new JLabel("Bill Type:");
        billType.setBounds(50, 240, 150, 25);
        billType.setFont(new Font("Tahoma", Font.BOLD, 14));
        billType.setForeground(Color.WHITE);
        panel.add(billType);

        billTypeCho = new Choice();
        billTypeCho.add("Normal");
        billTypeCho.add("Industrial");
        billTypeCho.setBounds(220, 240, 200, 25);
        billTypeCho.setBackground(new Color(227, 233, 243));
        panel.add(billTypeCho);

        // Billing Information
        JLabel day = new JLabel("30 days billing time...");
        day.setBounds(50, 280, 300, 25);
        day.setFont(new Font("Tahoma", Font.ITALIC, 13));
        day.setForeground(Color.WHITE);
        panel.add(day);

        JLabel note = new JLabel("Note:");
        note.setBounds(50, 320, 100, 25);
        note.setFont(new Font("Tahoma", Font.BOLD, 14));
        note.setForeground(Color.WHITE);
        panel.add(note);

        JLabel note1 = new JLabel("By default, the bill is calculated for 30 days only.");
        note1.setBounds(50, 340, 350, 25);
        note1.setFont(new Font("Tahoma", Font.ITALIC, 13));
        note1.setForeground(Color.WHITE);
        panel.add(note1);

        // Submit Button (Deep Blue with White Text)
        submit = new JButton("Submit");
        submit.setBounds(190, 390, 120, 30);
        submit.setBackground(new Color(0, 123, 255)); // Deep Blue
        submit.setForeground(Color.WHITE);
        submit.setFont(new Font("Tahoma", Font.BOLD, 14));
        submit.addActionListener(this);
        panel.add(submit);

        // Set Layout and Add Panel
        setLayout(null);
        add(panel);

        // Right-side Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/view_info.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imgLabel = new JLabel(i3);
        imgLabel.setBounds(520, 100, 200, 200);
        add(imgLabel);

        // Frame Settings
        getContentPane().setBackground(new Color(245, 237, 237)); // Light Gray Background
        setSize(750, 500);
        setLocation(400, 200);
        setVisible(true);
        setResizable(false);
    }

    public static void main(String[] args) {
        new MeterInfo("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
if (e.getSource()==submit){
    String smeter=mtrNumber;
    String smeterLoc=meterLocCho.getSelectedItem();
    String smeterType=meterTypeCho.getSelectedItem();
    String sphasecode=phaseCodeCho.getSelectedItem();
    String sbillType=billTypeCho.getSelectedItem();
    String sday="30";
    String query_meterInfo="insert into meter_info values('"+smeter+"','"+smeterLoc+"','"+smeterType+"','"+sphasecode+"','"+sbillType+"','"+sday+"')";
    try{
        Database c =new Database();
        c.statement.executeUpdate(query_meterInfo);
        JOptionPane.showMessageDialog(null,"Meter information submitted successfully");
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}
else{
    setVisible(false);
}
    }

}
